package loaders;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.Session;
import redis.clients.jedis.UnifiedJedis;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SessionLoader extends JedisLoader {

    private final List<Session> sessions = new ArrayList<>();

    public SessionLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        super(objectMapper, jedis);
    }

    @Override
    protected void process() {
        Path path = Paths.get("sources", "sessions.csv");
        try {
            Files.readAllLines(path)
                    .stream()
                    .skip(1)
                    .forEach(csv -> sessions.add(Session.of(csv)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    protected void createIndex() {
    }

    @Override
    protected void updateJedis() throws IOException {

        for (Session session : sessions) {
            String sessionJSON = objectMapper.writeValueAsString(session);
            jedis.set(session.getSessionId(), sessionJSON);
        }

    }
}


