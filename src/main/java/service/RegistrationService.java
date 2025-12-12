package service;

import domain.User;
import lombok.AllArgsConstructor;
import repository.LogPasRepository;

import java.nio.charset.StandardCharsets;

@AllArgsConstructor
public class RegistrationService {
    private final LogPasRepository logPasRepository;
    private final EncryptionService encryptionService;


    public void registation(String login,String password, User user) {
        if (logPasRepository.save(login, password, user)) {
            StringBuilder sbe = new StringBuilder();
            sbe.append(user.getId() + ",");
            sbe.append(user.getLogin() + ",");
            sbe.append(user.getPasswordHash() + ",");
            sbe.append(user.getFio() + ",");
            sbe.append(user.getRole() + ",");
            sbe.append(user.getCreatedAt() + ",");
            sbe.append(user.getModifiedAt());
            sbe.append("\n");
            var content = sbe.toString();
            var passwordHash = encryptionService.hashPassword("123");
            var encryptedContent = encryptionService.encrypt(content.getBytes(StandardCharsets.UTF_8), passwordHash);
            StringBuilder sb = new StringBuilder();
            sb.append("Регистрация прошла успешно\n");
            sb.append("Ваш логин " + login + "\n");
            sb.append("Ваш пароль " + password + "\n");

            System.out.println(sb.toString());

        } else {
            System.out.println("Логин занят");
        }

    }


}
