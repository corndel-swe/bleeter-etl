package loaders;


import com.fasterxml.jackson.databind.ObjectMapper;
import redis.clients.jedis.UnifiedJedis;
import java.io.IOException;

public abstract class JedisLoader {

    protected ObjectMapper objectMapper;
    protected UnifiedJedis jedis;
    protected boolean setIndex;

    public JedisLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        this.objectMapper = objectMapper;
        this.jedis = jedis;
    }

    public JedisLoader(ObjectMapper objectMapper, UnifiedJedis jedis, boolean setIndex) {
        this.objectMapper = objectMapper;
        this.jedis = jedis;
        this.setIndex = setIndex;
    }

    public final void load() throws IOException {
        System.out.println(this.getClass().getSimpleName());

        if (setIndex) {
            System.out.println(" - Creating Index");
            createIndex();
        }

        System.out.println(" - Processing");
        process();

        System.out.println(" - Updating Redis");
        updateJedis();

        System.out.println(" - Updating Complete");
    }

    protected abstract void process() throws IOException;

    protected abstract void createIndex();

    protected abstract void updateJedis() throws IOException;

}
