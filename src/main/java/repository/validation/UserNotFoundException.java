package repository.validation;

import java.util.UUID;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(UUID id) {
        super("User not found");
    }

    public UserNotFoundException(String login) {
        super("User not found");
    }
}
