package service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.jdi.connect.Connector;
import config.JacksonConfiguration;
import domain.User;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MetadataService {
    private final ObjectMapper mapper;
    private final FileStorageService fileStorageService;

    public MetadataService(FileStorageService fileStorageService) {
        mapper = JacksonConfiguration.initJackson();
        this.fileStorageService = fileStorageService;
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

    public void loadSingle() {
        String metadataJson = fileStorageService.readSingle();
        try {
            User singleUser = JacksonConfiguration.initJackson().readValue(metadataJson, User.class);
            System.out.println("ОК: " + singleUser.getLogin());
        } catch (Exception e) {
            System.err.println("❌ Точная ошибка десериализации:");
            e.printStackTrace(); // <--- Здесь будет истинная ошибка Jackson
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
            Map<UUID, User> map = mapper.readValue(metadataJson, Map.class);

            /*for (Map.Entry<UUID, User> entry : map.entrySet()) {

            }*/

            return map;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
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
