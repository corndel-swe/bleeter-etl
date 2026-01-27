class NotificationLoader {
  #redisClient;
  #db;

  constructor(redisClient, db) {
    this.#redisClient = redisClient;
    this.#db = db;
  }

  async load() {
    // Todo: Implement this method
    const notifications = await this.#db.raw("select * from notifications");
    this.#db.destroy()
    for (const notification of notifications) {
      await this.#redisClient.json.set(
        `notification:${notification.notification_id}`,
        "$",
        notification,
      );
    }
  }
}

export default NotificationLoader;
