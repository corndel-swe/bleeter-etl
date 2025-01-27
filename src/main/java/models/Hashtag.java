package models;

import lombok.Getter;
import redis.clients.jedis.search.schemafields.NumericField;
import redis.clients.jedis.search.schemafields.SchemaField;
import redis.clients.jedis.search.schemafields.TextField;

@Getter
public class Hashtag {
    private final String name;
    private int count = 1;

    public Hashtag(String name) {
        this.name = name;
    }

    public void increment() {
        count += 1;
    }

    public static SchemaField[] getSchemaFields() {
        return new SchemaField[]{
                TextField.of("$.name").as("name"),
                NumericField.of("$.count").as("count")
        };
    }
}
