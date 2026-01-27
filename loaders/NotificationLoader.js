class NotificationLoader {
  #redisClient;

  constructor(redisClient) {
    this.#redisClient = redisClient;
  }

  async load() {
    // Todo: Implement this method
  }
}

export default NotificationLoader;
