package loaders;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.Session;
import redis.clients.jedis.UnifiedJedis;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class SessionLoader implements JedisLoader {

    private final ObjectMapper objectMapper;
    private final UnifiedJedis jedis;

    public SessionLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        this.objectMapper = objectMapper;
        this.jedis = jedis;
    }

    @Override
    public void load() throws RuntimeException {
        Path path = Paths.get("sources", "sessions.csv");
        try {
            Files.readAllLines(path)
                    .stream()
                    .skip(1)
                    .forEach(csv -> {
                        System.out.println(csv);
                        // TODO: Finish implementation
                        // - Map CSV columns to a Session object
                        // - Use the ObjectMapper to Serialize to JSON
                        // - Choose a predictable Redis key
                        // - Store in RedisJSON
                    });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}


