package projects.aiimggenstudio.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

import projects.aiimggenstudio.entity.User;

public interface UserRepository extends MongoRepository<User, String> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
