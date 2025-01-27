package loaders;

import com.fasterxml.jackson.databind.ObjectMapper;
import db.SqliteDB;
import models.Hashtag;
import redis.clients.jedis.UnifiedJedis;
import redis.clients.jedis.search.FTCreateParams;
import redis.clients.jedis.search.IndexDataType;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HashtagLoader extends JedisLoader {

    private final Map<String, Hashtag> hashTags = new HashMap<>();

    public HashtagLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        super(objectMapper, jedis, true);
    }

    private String readBleetsFromArchiveText() throws IOException {
        Path path = Paths.get("sources/bleets_archive.txt");
        return Files.readString(path);
    }

    private String readBleetsFromSQLite() throws IOException {
        String query = "SELECT content FROM bleets";

        StringBuilder builder = new StringBuilder();

        try (var connection = SqliteDB.getConnection();
             var statement = connection.createStatement();
             var resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                builder.append(resultSet.getString(1)).append("\n");
            }

        } catch (Exception e) {
            throw new IOException("Error reading from database", e);
        }

        return builder.toString();
    }

    @Override
    protected void process() throws IOException {

        String text = readBleetsFromArchiveText() + "\n" + readBleetsFromSQLite();
        String regex = "#[^\\s\\n]+";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String hashtag = matcher.group().substring(1);
            hashTags.computeIfAbsent(hashtag, Hashtag::new).increment();
        }
    }

    @Override
    protected void createIndex() {
        jedis.ftCreate("idx:hashtag",
                FTCreateParams.createParams()
                        .on(IndexDataType.JSON)
                        .addPrefix("hashtag:"), Hashtag.getSchemaFields());
    }

    @Override
    protected void updateJedis() throws IOException {
        for (Hashtag hashtag : hashTags.values()) {
            String hashTagJSON = objectMapper.writeValueAsString(hashtag);
            jedis.jsonSet("hashtag:" + hashtag.getName(), hashTagJSON);
        }
    }

}
