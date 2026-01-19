package loaders;

import com.fasterxml.jackson.databind.ObjectMapper;
import redis.clients.jedis.UnifiedJedis;

public class HashtagLoader implements JedisLoader {

    private final ObjectMapper objectMapper;
    private final UnifiedJedis jedis;

    public HashtagLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        this.objectMapper = objectMapper;
        this.jedis = jedis;
    }

    @Override
    public void load() throws RuntimeException {

    }
}
