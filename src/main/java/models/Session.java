package models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Session {
    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("session_start")
    private String sessionStart;

    @JsonProperty("session_end")
    private String sessionEnd;

    @JsonProperty("ip_address")
    private String ipAddress;

    @JsonProperty("device_type")
    private String deviceType;

    private String country;

    @JsonProperty("session_token")
    private String sessionToken;

    public Session() {
    }

    public Session(String sessionId, String userId, String sessionStart, String sessionEnd, String ipAddress, String deviceType, String country, String sessionToken) {
        this.sessionId = sessionId;
        this.userId = userId;
        this.sessionStart = sessionStart;
        this.sessionEnd = sessionEnd;
        this.ipAddress = ipAddress;
        this.deviceType = deviceType;
        this.country = country;
        this.sessionToken = sessionToken;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSessionStart() {
        return sessionStart;
    }

    public void setSessionStart(String sessionStart) {
        this.sessionStart = sessionStart;
    }

    public String getSessionEnd() {
        return sessionEnd;
    }

    public void setSessionEnd(String sessionEnd) {
        this.sessionEnd = sessionEnd;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(String deviceType) {
        this.deviceType = deviceType;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public void setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
    }
}
