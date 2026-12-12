package com.sample;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

public class ResourceCatalog {
    private final JSONObject root;

    public ResourceCatalog(String path) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(path)) {
            if (is == null) {
                throw new IllegalStateException("Nie znaleziono pliku zasobów: " + path);
            }
            String content = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            this.root = new JSONObject(content);
        } catch (IOException e) {
            throw new RuntimeException("Błąd odczytu pliku zasobów: " + path, e);
        }
    }

    public String prompt(String key) {
        return get("prompts", key);
    }

    public String option(String key) {
        return get("options", key);
    }

    public String album(String key) {
        return get("albums", key);
    }

    private String get(String section, String key) {
        JSONObject obj = root.optJSONObject(section);
        return (obj != null && obj.has(key)) ? obj.getString(key) : key;
    }
}