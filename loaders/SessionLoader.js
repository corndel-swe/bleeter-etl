import { readFile } from "fs/promises";

class SessionLoader {
  #redisClient;

  constructor(redisClient) {
    this.#redisClient = redisClient;
  }

  async load() {
    const data = await readFile("./sources/sessions.csv", "utf8");

    //  Read the CSV file and skip the header row
    const sessionsCSVRows = data.split("\n").slice(1);

    for (let index = 0; index < sessionsCSVRows.length; index++) {
      const sessionRow = sessionsCSVRows[index];
      // console.log(sessionRow);
      // console.log(typeof sessionRow);
      //  TODO: Finish implementation
      //  - Parse each CSV row into a session object using column headers as keys
      //  - Reference ./sources/sessions.csv to identify available columns and data structure
      //  - Generate a Redis key in format: session:{session_id}
      //  - Store the session object in Redis using redis.json.set()
      //  - Not all are loading, something is not right in for loop can you spot it?

      const [
        session_id,
        user_id,
        session_start,
        session_end,
        ip_address,
        device_type,
        country,
        session_token,
      ] = sessionRow.split(",");

      await this.#redisClient.json.set("session:" + session_id, "$", {
        session_id,
        user_id,
        session_start,
        session_end,
        ip_address,
        device_type,
        country,
        session_token,
      });
    }
  }
}

export default SessionLoader;
