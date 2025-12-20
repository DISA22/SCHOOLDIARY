package service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jdi.connect.Connector;
import config.JacksonConfiguration;
import domain.ScheduleAndGrade;
import domain.User;

import java.time.LocalDate;
import java.util.*;

public class MetadataService {
    private final ObjectMapper mapper;
    private final FileStorageService fileStorageService;

    public MetadataService(FileStorageService fileStorageService) {
        mapper = JacksonConfiguration.initJackson();
        this.fileStorageService = fileStorageService;
    }

    public void saveScheduleData(Map<LocalDate, ScheduleAndGrade> scheduleData) {
        String json;
        try {
            json = mapper.writeValueAsString(prepareScheduleData(scheduleData));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        fileStorageService.saveScheduledata(json);
    }

    public void saveMetadata(Map<UUID, User> metadata) {
        String json;
        try {
            json = mapper.writeValueAsString(prepareData(metadata));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        fileStorageService.saveMetadata(json);
    }

    public void saveBasedata(Map<String, User> basedata) {
        String json;
        try {
            json = mapper.writeValueAsString(prepareBaseData(basedata));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        fileStorageService.saveBasedata(json);
    }

    public Map<LocalDate, ScheduleAndGrade> loadSchedule() {
        String metadataJson = fileStorageService.readScheduleContent();
        if (metadataJson == null || metadataJson.isEmpty()) {
            return new HashMap<>();
        }

        try {
            Map<LocalDate, ScheduleAndGrade> map = mapper.readValue(metadataJson, new TypeReference<Map<LocalDate, ScheduleAndGrade>>() {
            });

            return map;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Map<String, User> loadLoginPassword() {
        String metadataJson = fileStorageService.readBasedata();
        if (metadataJson == null || metadataJson.isEmpty()) {
            return new HashMap<>();
        }

        try {
            Map<String, User> map = mapper.readValue(metadataJson, new TypeReference<Map<String, User>>() {
            });

            return map;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }

    public Map<UUID, User> loadUsers() {
        String metadataJson = fileStorageService.readMetadata();
        if (metadataJson == null || metadataJson.isEmpty()) {
            return new HashMap<>();
        }

        try {
            Map<UUID, User> map = mapper.readValue(metadataJson, new TypeReference<Map<UUID, User>>() {
            });

            /*for (Map.Entry<UUID, User> entry : map.entrySet()) {

            }*/

            return map;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private HashMap<LocalDate, ScheduleAndGrade> prepareScheduleData(Map<LocalDate, ScheduleAndGrade> metadata) {
        var copy = new HashMap<LocalDate, ScheduleAndGrade>();

        for (Map.Entry<LocalDate, ScheduleAndGrade> entry : metadata.entrySet()) {
            ScheduleAndGrade copySchedule = entry.getValue().clone();
            copySchedule.setSchedule(new ArrayList<>());
            copy.put(entry.getKey(), copySchedule);

        }

        return copy;
    }

    private HashMap<UUID, User> prepareData(Map<UUID, User> metadata) {
        var copy = new HashMap<UUID, User>();

        for (Map.Entry<UUID, User> entry : metadata.entrySet()) {
            User copyUser = entry.getValue().clone();
            //copyUser.setLogin(copyUser.getLogin().);
            copy.put(entry.getKey(), copyUser);

        }

        return copy;
    }

    private HashMap<String, User> prepareBaseData(Map<String, User> metadata) {
        var copy = new HashMap<String, User>();

        for (Map.Entry<String, User> entry : metadata.entrySet()) {
            User copyUser = entry.getValue().clone();
            //copyUser.setLogin(copyUser.getLogin().);
            copy.put(entry.getKey(), copyUser);

        }

        return copy;
    }
}
