package projects.aiimggenstudio.dto.request.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Email is required to proceed login.")
    @Email(message = "Enter email is not valid format")
    private String email;

    @NotBlank(message = "Please enter the password to proceed")
    private String password;

}
