package service;

import domain.ScheduleAndGrade;
import domain.User;
import lombok.AllArgsConstructor;
import repository.ScheduleAndGradeRepository;
import repository.UserRepository;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

@AllArgsConstructor
public class ScheduleAndGradeService {
    private final ScheduleAndGradeRepository scheduleAndGradeRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;
    private final EncryptionService encryptionService;



    public ScheduleAndGrade saveDoc(LocalDate date, ArrayList<String> schedule, String grade) {
        ScheduleAndGrade doc = new ScheduleAndGrade(date, schedule, grade, LocalDateTime.now(), LocalDateTime.now());
        scheduleAndGradeRepository.save(doc);
        var passwordHash = encryptionService.hashPassword(String.valueOf(date));
        var encryptedContent = encryptionService.encrypt(String.valueOf(schedule).getBytes(StandardCharsets.UTF_8), String.valueOf(date));
        fileStorageService.saveDocumentContent(date, encryptedContent);

        return doc;
    }

    public String readSchedule(byte[] encryptedContent, String password, String passwordHash) {
        if (!encryptionService.verifyPassword(password, passwordHash))
            throw new RuntimeException("У вас нет доступа на чтение файла");

        return new String(encryptionService.decrypt(encryptedContent, password), StandardCharsets.UTF_8);
    }

    public ScheduleAndGrade getScheduleByDate(LocalDate date) {
        return scheduleAndGradeRepository.findByDate(date);
    }


}
