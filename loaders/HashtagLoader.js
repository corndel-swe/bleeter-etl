import { readFile } from "fs/promises";
class HashtagLoader {
  #redisClient;
  #db;

  constructor(redisClient, db) {
    this.#redisClient = redisClient;
    this.#db = db;
  }

  async load() {
    // Todo: Implement this method
    const rows = await this.readBleetsFromDB();
    const lines = await this.readBleetsFromTxt();
    const pattern = /#(\w+)/g;

    const counts = [...rows, ...lines].reduce((acc, cur) => {
      const hashtags = cur.match(pattern) || [];

      hashtags.forEach((hashtag) => {
        acc.set(hashtag, (acc.get(hashtag) || 0) + 1);
      });

      return acc;
    }, new Map());

    for (const [hashtag, count] of counts) {
      console.log(`Storing ${hashtag} with count ${count}`);
      await this.#redisClient.set(`hashtag:${hashtag}`, count);
    }
  }

  async readBleetsFromTxt() {
    const data = await readFile("./sources/bleets_archive.txt", "utf8");
    const lines = data.split("\n");
    return lines;
  }

  async readBleetsFromDB() {
    const rows = (await this.#db.raw("select content from bleets")).map(
      (row) => row.content,
    );
    this.#db.destroy();
    return rows;
  }
}

export default HashtagLoader;
