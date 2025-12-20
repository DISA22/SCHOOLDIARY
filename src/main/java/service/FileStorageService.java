package service;

import domain.User;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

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

    public List<byte[]> readAllDocument() throws IOException {
        List<byte[]> decryptedDataList = new ArrayList<>();

        File[] files = contentDirectory.toFile().listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    System.out.println("file " + file.getName());
                    byte[] data = Files.readAllBytes(file.toPath());

                    byte[] decryptedData = encryptionService.decrypt(data, "123");
                    System.out.println("Content: \n" + new String(decryptedData, StandardCharsets.UTF_8) + "\n");

                    decryptedDataList.add(decryptedData);
                }
            }
        }

        return decryptedDataList;
    }

    public ArrayList<String> readEncryptedDocument(LocalDate date) {
        ArrayList<String> decryptedDataList = new ArrayList<>();
        Path contentFile = contentDirectory.resolve(date + ".enc");

        try {
            byte[] data = Files.readAllBytes(contentFile);
            byte[] decryptedData = encryptionService.decrypt(data, "123");

            decryptedDataList.add(new String(decryptedData));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return decryptedDataList;
    }


    public void saveUsers(User users, byte[] user) {
        try {
            Path contentFile = contentDirectory.resolve("users.enc");
            Files.write(contentFile, user, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла " + e.getMessage());
        }
    }

    public void saveScheduledata(String json) {
        try {
            Path metadataFile = storageDirectory.resolve("scheduledata.json");
            Files.write(metadataFile, json.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException(e);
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

    public String readMetadata() {
        try {
            Path metadataFile = storageDirectory.resolve("metadata.json");
            return Files.readString(metadataFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String readScheduleContent() {
        try {
            Path metadataFile = storageDirectory.resolve("scheduledata.json");
            return Files.readString(metadataFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
