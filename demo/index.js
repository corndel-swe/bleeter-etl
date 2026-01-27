import { redisClient } from "../config.js";

await redisClient.connect();

console.log("\n----------");
console.log("KEY VALUE STORE");
console.log("----------\n");

await redisClient.set("1", "bulbsaur");
await redisClient.set("2", "ivysaur");

console.log(await redisClient.get("1"));

await redisClient.set("1", "bulbasaur");

console.log(await redisClient.get("1"));

console.log(await redisClient.keys("*"));

await redisClient.flushAll();

console.log("\n----------");
console.log("DOCUMENT STORE REDIS JSON");
console.log("----------\n");

const bulbasaur = {
  id: 1,
  name: "bulbasaur",
  url: "https://pokeapi.co/api/v2/pokemon/1/",
  starter: null,
};

const ivysaur = {
  id: 2,
  name: "ivysaur",
  url: "https://pokeapi.co/api/v2/pokemon/2/",
  starter: "bulbasaur",
};

const venusaur = {
  id: 3,
  name: "venusaur",
  url: "https://pokeapi.co/api/v2/pokemon/3/",
  starter: "bulbasaur",
};

await Promise.all([
  redisClient.json.set("1", "$", bulbasaur),
  redisClient.json.set("2", "$", ivysaur),
  redisClient.json.set("3", "$", venusaur),
]);

const keys = await redisClient.keys("*");

for (const key of keys) {
  console.log(await redisClient.json.get(key));
}

await redisClient.flushAll();

console.log("\n----------");
console.log("SEARCH ENGINE REDIS SEARCH");
console.log("----------\n");

const schema = {
  "$.id": {
    type: "NUMERIC",
    AS: "id",
  },
  "$.name": {
    type: "TEXT",
    sortable: true,
    AS: "name",
  },
  "$.url": {
    type: "TEXT",
    AS: "url",
  },
  "$.starter": {
    type: "TEXT",
    AS: "starter",
  },
};

await redisClient.ft.create("idx:pokemon", schema, {
  ON: "JSON",
  PREFIX: "pokemon:",
});

await Promise.all([
  redisClient.json.set("pokemon:" + bulbasaur.id, "$", bulbasaur),
  redisClient.json.set("pokemon:" + ivysaur.id, "$", ivysaur),
  redisClient.json.set("pokemon:" + venusaur.id, "$", venusaur),
]);

const all = "*";
const nameEndsWithSaur = "@name:*saur";
const idWithinRange = "@id:[2 3]";
const directMatch = "@name:bulbasaur";

const query = await redisClient.ft.search("idx:pokemon", idWithinRange);

if (query.total) {
  query.documents.forEach((doc) => {
    console.log(doc.value);
  });
}

await redisClient.destroy();
