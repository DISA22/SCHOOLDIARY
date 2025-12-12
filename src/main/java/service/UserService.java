package service;

import domain.Role;
import domain.User;
import lombok.AllArgsConstructor;
import repository.UserRepository;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;



public class UserService {
    private final UserRepository userRepository;

    private final EncryptionService encryptionService;


    public UserService(UserRepository userRepository, EncryptionService encryptionService) {
        this.userRepository = userRepository;
        this.encryptionService = encryptionService;
    }


    public User saveUser(String login, String password, String fio, Role userRole) {
        UUID id = UUID.randomUUID();
        var passwordHash = encryptionService.hashPassword(password);
        User user = new User(id, login, passwordHash, fio, userRole, LocalDateTime.now(), LocalDateTime.now());
        userRepository.save(user);


        return user;
    }


    public User getUser(String login) {
        return userRepository.getByLogin(login);
    }




}
