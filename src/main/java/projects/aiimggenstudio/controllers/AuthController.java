package projects.aiimggenstudio.controllers;

import org.springframework.web.bind.annotation.*;
import projects.aiimggenstudio.services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


}
