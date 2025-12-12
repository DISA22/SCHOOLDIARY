package service;

import domain.Role;
import domain.User;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FileStorageService {
    private final Path storageDirectory;
    private final Path contentDirectory;
    private final EncryptionService encryptionService;


    public FileStorageService(String baseDirectory, EncryptionService encryptionService) {
        storageDirectory = Paths.get(baseDirectory);
        this.encryptionService = encryptionService;
        contentDirectory = storageDirectory.resolve("content");
        initDirectories();
    }

    private void initDirectories() {
        try {
            Files.createDirectories(storageDirectory);
            Files.createDirectories(contentDirectory);
        } catch (IOException e) {
            System.err.println("Ошибка при создании директории " + e.getMessage());
        }
    }

    public void saveDocumentContent(LocalDate date, byte[] schedule) {
        try {
            Path contentFile = contentDirectory.resolve(date + ".enc");
            Files.write(contentFile, schedule, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла " + e.getMessage());
        }
    }

    public void saveUsers(User users, byte[] user) {
        try {
            Path contentFile = contentDirectory.resolve("users.enc");
            Files.write(contentFile, user, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла " + e.getMessage());
        }
    }

    public void saveMetadata(String json) {
        try {
            Path metadataFile = storageDirectory.resolve("metadata.json");
            Files.write(metadataFile, json.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void saveBasedata(String json) {
        try {
            Path metadataFile = storageDirectory.resolve("base-data.json");
            Files.write(metadataFile, json.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String readBasedata() {
        try {
            Path metadataFile = storageDirectory.resolve("base-data.json");
            return Files.readString(metadataFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String readSingle() {
        try {
            Path metadataFile = storageDirectory.resolve("singleUserJson.json");
            return Files.readString(metadataFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String readMetadata() {
        try {
            Path metadataFile = storageDirectory.resolve("metadata.json");
            return Files.readString(metadataFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public byte[] readScheduleContent(LocalDate date) {
        try {
            Path contentFile = contentDirectory.resolve(date + ".enc");
            return Files.readString(contentFile).getBytes(StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
