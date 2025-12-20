package org.example;

import UI.ConsoleUI;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import config.JacksonConfiguration;
import domain.ScheduleAndGrade;
import domain.User;
import repository.LogPasRepository;
import repository.ScheduleAndGradeRepository;
import repository.UserRepository;
import service.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final String STORAGE_DIRECTORY = "document_storage";

    static void test() throws IOException {
        var mapper = JacksonConfiguration.initJackson();

        String baseDataJson = Files.readString(Path.of("C:\\Users\\Динар\\IdeaProjects\\SCHOOL_DIARY_second_try\\document_storage\\base-data.json"));

        try {
            String ser = mapper.writeValueAsString(baseDataJson);
            System.out.println(ser);
        } catch (Exception e) {
            System.err.println(" Точная ошибка десериализации:");
            e.printStackTrace(); // <--- Здесь будет истинная ошибка Jackson
        }


    }

    public static void main(String[] args) throws IOException {

        //test();




        EncryptionService encryptionService = new EncryptionService();
        FileStorageService fileStorageService = new FileStorageService(STORAGE_DIRECTORY, encryptionService);
        MetadataService metadataService = new MetadataService(fileStorageService);
        ScheduleAndGradeRepository scheduleAndGradeRepository = new ScheduleAndGradeRepository(metadataService,fileStorageService);
        LogPasRepository logPasRepository = new LogPasRepository(fileStorageService, metadataService);

        UserRepository userRepository = new UserRepository(metadataService);

        RegistrationService registrationService = new RegistrationService(logPasRepository, encryptionService);
        ScheduleAndGradeService scheduleAndGradeService = new ScheduleAndGradeService(scheduleAndGradeRepository, userRepository, fileStorageService, encryptionService);
        UserService userService = new UserService(userRepository, encryptionService);

        AuthorizationService authorizationService = new AuthorizationService(logPasRepository, fileStorageService, encryptionService);
        //byte[] s = "123123".getBytes();
        //byte[] a = encryptionService.encrypt(s, "123");
        //System.out.println(new String(a));
        //System.out.println("asad");

        //System.out.println(new String(encryptionService.decrypt(a, "123")));

        ConsoleUI consoleUI = new ConsoleUI(userService, scheduleAndGradeService, registrationService, authorizationService);

        //fileStorageService.readAllDocument();
        consoleUI.start();

    }
}