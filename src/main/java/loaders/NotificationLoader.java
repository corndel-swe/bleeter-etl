package loaders;

import com.fasterxml.jackson.databind.ObjectMapper;
import db.SqliteDB;
import models.Notification;
import redis.clients.jedis.UnifiedJedis;
import redis.clients.jedis.json.Path2;
import redis.clients.jedis.search.FTCreateParams;
import redis.clients.jedis.search.IndexDataType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NotificationLoader extends JedisLoader {

    private final List<Notification> notifications = new ArrayList<>();

    public NotificationLoader(ObjectMapper objectMapper, UnifiedJedis jedis) {
        super(objectMapper, jedis, true);
    }

    @Override
    protected void process() throws IOException {
        String query = "SELECT * FROM notifications";

        try (var connection = SqliteDB.getConnection();
             var statement = connection.createStatement();
             var resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                Notification notification = Notification.of(resultSet);
                notifications.add(notification);
            }

        } catch (Exception e) {
            throw new IOException("Error reading from database", e);
        }
    }

    @Override
    protected void createIndex() {
        for (String notificationType : List.of("like", "comment")) {
            jedis.ftCreate("idx:" + notificationType,
                    FTCreateParams.createParams()
                            .on(IndexDataType.JSON)
                            .addPrefix(notificationType + ":"),
                    Notification.getSchemaFields()
            );
        }
    }

    @Override
    protected void updateJedis() throws IOException {
        for (Notification notification : notifications) {
            String notificationJSON = objectMapper.writeValueAsString(notification);
            String prefix = notification.getLikeId() != null ? "like:" : "comment:";
            jedis.jsonSet(prefix + notification.getNotificationId(), new Path2("$"), notificationJSON);
        }
    }

    private void processNotifications() throws IOException {
        // REPLACED BY OTHER PROCESS METHOD 
        String query = "SELECT * FROM notifications";

        try (var connection = SqliteDB.getConnection();
             var statement = connection.createStatement();
             var resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {
                notifications.add(Notification.of(resultSet));
            }

        } catch (Exception e) {
            throw new IOException("Error reading from database", e);
        }
    }
}
