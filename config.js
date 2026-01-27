import redis from "redis";
import knex from "knex";
import "dotenv/config";

if (!process.env.REDIS_URL || !process.env.DB_URL) {
  console.log("Both REDIS_URL & DB_URL environment variables need to be set");
}

const db = knex({
  client: "sqlite3",
  connection: { filename: process.env.DB_URL },
  useNullAsDefault: true,
});

const redisClient = redis.createClient({
  url: process.env.REDIS_URL,
});

redisClient.on("error", (err) => console.log("Redis Client Error", err));

export { db, redisClient };
