package util;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class JsonDataProcessor {

    private static final Gson GSON = new Gson();

    private JsonDataProcessor() {
    }

    public static JsonObject getObjectFromJson(String pathToJson, String key1, String key2) throws IOException {
        String jsonString = new String(Files.readAllBytes(Paths.get(pathToJson)), StandardCharsets.UTF_8);
        JsonObject jsonObject = GSON.fromJson(jsonString, JsonObject.class);
        JsonObject key1Object = jsonObject.getAsJsonObject(key1);
        return key1Object.getAsJsonObject(key2);
    }
}
