package service;

import domain.User;
import repository.LogPasRepository;
import repository.validation.UserNotFoundException;

public class AuthorizationService {
    private final LogPasRepository logPasRepository;
    private final FileStorageService fileStorageService;
    private final EncryptionService encryptionService;

    public AuthorizationService(LogPasRepository logPasRepository, FileStorageService fileStorageService, EncryptionService encryptionService) {
        this.logPasRepository = logPasRepository;
        this.fileStorageService = fileStorageService;
        this.encryptionService = encryptionService;
    }

    public boolean authorization(String login, String password) {
        User user = logPasRepository.checkLogin(login);
        if (user == null) throw new UserNotFoundException(login);
        return user.getPasswordHash().equals(encryptionService.hashPassword(password));
    }
}
