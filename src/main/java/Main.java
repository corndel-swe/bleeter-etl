import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.cdimascio.dotenv.Dotenv;
import loaders.HashtagLoader;
import loaders.JedisLoader;
import loaders.NotificationLoader;
import loaders.SessionLoader;
import redis.clients.jedis.UnifiedJedis;

public class Main {
    private static final Dotenv dotenv = Dotenv.load();

    public static void main(String[] args) {
        var redisUrl = dotenv.get("REDIS_URL");

        if (redisUrl == null) {
            throw new RuntimeException("REDIS_URL ENVIRONMENT VARIABLE NOT FOUND");
        }

        try (UnifiedJedis jedis = new UnifiedJedis(redisUrl)) {
            ObjectMapper objectMapper = new ObjectMapper();

            JedisLoader[] loaders = {
                    new SessionLoader(objectMapper, jedis),
                    new NotificationLoader(objectMapper, jedis),
                    new HashtagLoader(objectMapper, jedis),
            };

            for (JedisLoader loader : loaders) {
                try {
                    loader.load();
                } catch (RuntimeException e) {
                    System.out.println(loader.getClass().getSimpleName() + "FAILED TO LOAD");
                    e.printStackTrace();
                }
            }
        }
    }
}




