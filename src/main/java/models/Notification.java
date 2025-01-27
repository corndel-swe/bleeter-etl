package models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import redis.clients.jedis.search.schemafields.SchemaField;
import redis.clients.jedis.search.schemafields.TextField;

import java.sql.ResultSet;
import java.sql.SQLException;

@Getter
@Setter
@AllArgsConstructor
public class Notification {
    @JsonProperty("notification_id")
    private String notificationId;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("notification_type")
    private String notificationType;

    @JsonProperty("bleet_id")
    private String bleetId;

    @JsonProperty("comment_id")
    private String commentId;

    @JsonProperty("like_id")
    private String likeId;

    @JsonProperty("created_at")
    private String createdAt;

    public static Notification of(ResultSet resultSet) throws SQLException {
        String notificationId = resultSet.getString("notification_id");
        String userId = resultSet.getString("user_id");
        String notificationType = resultSet.getString("notification_type");
        String bleetId = resultSet.getString("bleet_id");
        String commentId = resultSet.getString("comment_id");
        String likeId = resultSet.getString("like_id");
        String createdAt = resultSet.getString("created_at");
        return new Notification(notificationId, userId, notificationType, bleetId, commentId, likeId, createdAt);
    }

    public static SchemaField[] getSchemaFields() {
        return new SchemaField[]{
                TextField.of("$.notification_id").as("notification_id"),
                TextField.of("$.user_id").as("user_id"),
                TextField.of("$.notification_type").as("notification_type"),
                TextField.of("$.bleet_id").as("bleet_id"),
                TextField.of("$.comment_id").as("comment_id"),
                TextField.of("$.like_id").as("like_id"),
                TextField.of("$.created_at").as("created_at"),
        };
    }
}
