package demo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.cdimascio.dotenv.Dotenv;
import redis.clients.jedis.UnifiedJedis;
import redis.clients.jedis.search.*;
import redis.clients.jedis.search.schemafields.NumericField;
import redis.clients.jedis.search.schemafields.SchemaField;
import redis.clients.jedis.search.schemafields.TextField;


public class Main {

    private static final Dotenv dotenv = Dotenv.load();

    private record Pokemon(int id, String name, String url, String starter) {
    }

    public static void main(String[] args) throws JsonProcessingException {

        printTitle("KEY VALUE STORE");

//        ----------
//        KEY VALUE STORE
//        ----------

        var redisUrl = dotenv.get("REDIS_URL");

        if (redisUrl == null) {
            throw new RuntimeException("REDIS_URL ENVIRONMENT VARIABLE NOT FOUND");
        }


        try (UnifiedJedis jedis = new UnifiedJedis()) {

            jedis.set("1", "bulbsaur");
            jedis.set("2", "ivysaur");

            System.out.println(jedis.get("1"));

            jedis.set("1", "bulbasaur");

            System.out.println(jedis.get("1"));

            System.out.println(jedis.keys("*"));

            jedis.flushAll();

            printTitle("DOCUMENT STORE REDIS JSON");

//        ----------
//        DOCUMENT STORE REDIS JSON
//        ----------

            Pokemon bulbasaur = new Pokemon(1, "bulbasaur", "https://pokeapi.co/api/v2/pokemon/1/", null);
            Pokemon ivysaur = new Pokemon(2, "ivysaur", "https://pokeapi.co/api/v2/pokemon/2/", "bulbasaur");
            Pokemon venusaur = new Pokemon(3, "venusaur", "https://pokeapi.co/api/v2/pokemon/3/", "bulbasaur");

            ObjectMapper objectMapper = new ObjectMapper();

            String bulbasaurAsString = objectMapper.writeValueAsString(bulbasaur);
            String ivysaurAsString = objectMapper.writeValueAsString(ivysaur);
            String venusaurAsString = objectMapper.writeValueAsString(venusaur);

            jedis.jsonSet("1", bulbasaurAsString);
            jedis.jsonSet("2", ivysaurAsString);
            jedis.jsonSet("3", venusaurAsString);

            for (String key : jedis.keys("*")) {
                System.out.println(jedis.jsonGet(key));
            }

            Pokemon pokemonJson = objectMapper.convertValue(jedis.jsonGet("1"), Pokemon.class);

            System.out.println(pokemonJson.id());

            jedis.flushAll();

            printTitle("SEARCH ENGINE REDIS SEARCH");

//        ----------
//        SEARCH ENGINE REDIS SEARCH
//        ----------

            SchemaField[] schema = {
                    NumericField.of("$.id").as("id"),
                    TextField.of("$.name").as("name").weight(5),
                    TextField.of("$.url").as("url").weight(.1),
                    TextField.of("$.starter").as("starter"),
            };

            jedis.ftCreate("idx:pokemon",
                    FTCreateParams.createParams()
                            .on(IndexDataType.JSON)
                            .addPrefix("pokemon:"),
                    schema
            );

            jedis.jsonSet("pokemon:1", bulbasaurAsString);
            jedis.jsonSet("pokemon:2", ivysaurAsString);
            jedis.jsonSet("pokemon:3", venusaurAsString);

            // QUERIES
            String all = "*";
            String nameEndsWithSaur = "@name:*saur";
            String idWithinRange = "@id:[2 3]";
            String directMatch = "@name:bulbasaur";

            Query query = new Query(all);

            query.getWithScores();

            SearchResult searchResult = jedis.ftSearch("idx:pokemon", query);

            for (Document doc : searchResult.getDocuments()) {
                System.out.println(doc);
            }
        }
    }

    public static void printTitle(String title) {
        System.out.println();
        System.out.println("-".repeat(10));
        System.out.println(title);
        System.out.println("-".repeat(10));
        System.out.println();
    }

}