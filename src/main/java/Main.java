import com.fasterxml.jackson.databind.ObjectMapper;
import loaders.HashtagLoader;
import loaders.JedisLoader;
import loaders.NotificationLoader;
import loaders.SessionLoader;
import redis.clients.jedis.UnifiedJedis;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        UnifiedJedis jedis = new UnifiedJedis("redis://localhost:6379");
        ObjectMapper objectMapper = new ObjectMapper();

        JedisLoader[] loaders = {
                new SessionLoader(objectMapper, jedis),
                new NotificationLoader(objectMapper, jedis),
                new HashtagLoader(objectMapper, jedis)
        };

        for (JedisLoader loader : loaders) {
            try {
                loader.load();
            } catch (IOException e) {
                System.out.println(loader.getClass().getSimpleName() + "FAILED TO LOAD");
                e.printStackTrace();
            }
        }

        jedis.close();
    }
}




