import SessionLoader from "./loaders/SessionLoader.js";
import NotificationLoader from "./loaders/NotificationLoader.js";
import HashtagLoader from "./loaders/HashtagLoader.js";
import { redisClient, db } from "./config.js";
import "dotenv/config";

await redisClient.connect();

const loaders = [
  new SessionLoader(redisClient),
  new NotificationLoader(redisClient, db),
  new HashtagLoader(redisClient, db),
];

for (const loader of loaders) {
  console.log(loader.constructor.name + " : Loading...");
  await loader.load();
  console.log(loader.constructor.name + " : Finished");
}

await redisClient.destroy();
