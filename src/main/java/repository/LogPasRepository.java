package repository;

import domain.User;
import repository.validation.UserNotFoundException;
import service.FileStorageService;
import service.MetadataService;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class LogPasRepository {
    private Map<String, User> users;
    private final FileStorageService fileStorageService;
    private final MetadataService metadataService;


    public LogPasRepository(FileStorageService fileStorageService, MetadataService metadataService) {
        this.fileStorageService = fileStorageService;
        this.metadataService = metadataService;
        this.users = metadataService.loadLoginPassword();
    }

    //сохранение данных регистрации пользователя
    public boolean save(String login, String password, User user) {
        if (users.containsKey(login)) {
            return false;
        }
        users.put(login,
                user);

        metadataService.saveBasedata(users);

        return true;
    }

    public User checkLogin(String login) {
        users = metadataService.loadLoginPassword();
        if (users == null) throw new UserNotFoundException("asdasda");
        return users.get(login);
    }


}
