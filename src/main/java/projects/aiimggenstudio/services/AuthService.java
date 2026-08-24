package projects.aiimggenstudio.services;

import org.springframework.stereotype.Service;
import projects.aiimggenstudio.repositories.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    public CreateUserResponse
}
