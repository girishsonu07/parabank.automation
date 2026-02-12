package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties props = new Properties();
    private static boolean loaded = false;

    private static void loadIfNeeded() {
        if (loaded) return;

        // Try multiple common names just in case user created wrong filename
        String[] names = { "config.properties", "config.prope", "config.property" };

        InputStream is = null;
        for (String name : names) {
            is = ConfigReader.class.getClassLoader().getResourceAsStream(name);
            if (is != null) break;
        }

        if (is == null) {
            throw new RuntimeException(
                    "Failed to load config.properties: config.properties not found. " +
                    "Put it in src/test/resources/"
            );
        }

        try (InputStream autoClose = is) {
            props.load(autoClose);
            loaded = true;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        loadIfNeeded();
        String val = props.getProperty(key);
        if (val == null || val.trim().isEmpty()) {
            throw new RuntimeException("Missing key in config.properties: " + key);
        }
        return val.trim();
    }

    public static String getOrDefault(String key, String defaultVal) {
        loadIfNeeded();
        String val = props.getProperty(key);
        if (val == null || val.trim().isEmpty()) return defaultVal;
        return val.trim();
    }

    public static String getOptional(String key, String defaultVal) {
        return getOrDefault(key, defaultVal);
    }

    public static int getInt(String key, int defaultVal) {
        String val = getOrDefault(key, null);
        if (val == null) return defaultVal;
        try {
            return Integer.parseInt(val.trim());
        } catch (Exception e) {
            return defaultVal;
        }
    }

    public static boolean getBool(String key, boolean defaultVal) {
        String val = getOrDefault(key, null);
        if (val == null) return defaultVal;
        val = val.trim().toLowerCase();
        return val.equals("true") || val.equals("yes") || val.equals("1");
    }
}