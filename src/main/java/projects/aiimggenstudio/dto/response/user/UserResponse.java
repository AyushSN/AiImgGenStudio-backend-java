package projects.aiimggenstudio.dto.response.user;

import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private LocalDateTime createdAt;

    public UserResponse(String id, String username, String email, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.createdAt = createdAt;
    }
}
