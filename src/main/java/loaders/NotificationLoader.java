package loaders;


import com.fasterxml.jackson.databind.ObjectMapper;
import redis.clients.jedis.UnifiedJedis;

public class NotificationLoader implements JedisLoader {

    private final ObjectMapper objectMapper;
    private final UnifiedJedis jedis;

    public NotificationLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        this.objectMapper = objectMapper;
        this.jedis = jedis;
    }

    @Override
    public void load() throws RuntimeException {

    }
}
