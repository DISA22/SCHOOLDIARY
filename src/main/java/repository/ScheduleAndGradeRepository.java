package repository;

import domain.ScheduleAndGrade;
import domain.User;
import service.FileStorageService;
import service.MetadataService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ScheduleAndGradeRepository {
    private final MetadataService metadataService;
    private final FileStorageService fileStorageService;
    private Map<LocalDate, ScheduleAndGrade> schedulesAndGrades = new HashMap<>();


    public ScheduleAndGradeRepository(MetadataService metadataService, FileStorageService fileStorageService) {
        this.metadataService = metadataService;
        schedulesAndGrades = metadataService.loadSchedule();
        this.fileStorageService = fileStorageService;
    }


    public void save(ScheduleAndGrade schedule) {
        schedulesAndGrades.put(schedule.getDate(),
                schedule);

        metadataService.saveScheduleData(schedulesAndGrades);
    }


    public ScheduleAndGrade findByDate(LocalDate date) {
        ArrayList<String> decryptedContent = fileStorageService.readEncryptedDocument(date);
        final ScheduleAndGrade schedule = schedulesAndGrades.get(date);
        schedule.setSchedule(decryptedContent);
        return schedule;
    }


}
