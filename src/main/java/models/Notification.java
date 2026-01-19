package models;

import com.fasterxml.jackson.annotation.JsonProperty;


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

    public Notification() {
    }

    public Notification(String notificationId, String userId, String notificationType, String bleetId, String commentId, String likeId, String createdAt) {
        this.notificationId = notificationId;
        this.userId = userId;
        this.notificationType = notificationType;
        this.bleetId = bleetId;
        this.commentId = commentId;
        this.likeId = likeId;
        this.createdAt = createdAt;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public String getBleetId() {
        return bleetId;
    }

    public void setBleetId(String bleetId) {
        this.bleetId = bleetId;
    }

    public String getCommentId() {
        return commentId;
    }

    public void setCommentId(String commentId) {
        this.commentId = commentId;
    }

    public String getLikeId() {
        return likeId;
    }

    public void setLikeId(String likeId) {
        this.likeId = likeId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
