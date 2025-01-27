package models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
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

    public static Session of(String[] args) {
        try {
            String session_id = args[0];
            String user_id = args[1];
            String session_start = args[2];
            String session_end = args[3];
            String ip_address = args[4];
            String device_type = args[5];
            String country = args[6];
            String session_token = args[7];
            return new Session(session_id, user_id, session_start, session_end, ip_address, device_type, country, session_token);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static Session of(String arg) {
        return of(arg.split(","));
    }

}
