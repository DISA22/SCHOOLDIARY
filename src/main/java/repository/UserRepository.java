package repository;

import domain.User;
import lombok.RequiredArgsConstructor;
import repository.validation.UserNotFoundException;
import service.EncryptionService;
import service.FileStorageService;
import service.MetadataService;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


public class UserRepository {
    private final MetadataService metadataService;
    private Map<UUID, User> users = new HashMap<>();

    public UserRepository(MetadataService metadataService) {
        this.metadataService = metadataService;
        users = metadataService.loadUsers();
    }

    public void save(User user) {
        users.put(user.getId(),
                user);
        metadataService.saveMetadata(users);
    }

    public User findById(UUID id) {
        final User user = users.get(id);
        if (users == null) {
            throw new UserNotFoundException(id);
        }

        return user;
    }

    public User getByLogin(String login) {
        for (Map.Entry<UUID, User> pair : users.entrySet()) {
            if (login.equals(pair.getValue().getLogin())) {
                return pair.getValue();
            }
        }
        return null;
    }

    public User getByFio(String fio) {
        for (Map.Entry<UUID, User> pair : users.entrySet()) {
            if (fio.equals(pair.getValue().getFio())) {
                return pair.getValue();
            }
        }
        return null;
    }

}
