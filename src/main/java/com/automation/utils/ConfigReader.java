package com.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        String environment = System.getProperty("env", "demo");

        String configPath = "config/" + environment + ".properties";

        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream(configPath)) {

            if (input == null) {
                throw new IllegalStateException("Configuration file not found: " + configPath);
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalStateException("Failed to load configuration file: " + configPath, e);
        }
    }

    private ConfigReader() {
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing or empty configuration property: " + key);
        }

        return value.trim();
    }

    public static int getIntProperty(String key) {

        String value = getProperty(key);

        try {
            return Integer.parseInt(value);

        } catch (NumberFormatException e) {
            throw new IllegalStateException("Invalid integer configuration for key: " + key, e);
        }
    }

    public static boolean getBooleanProperty(String key) {

        String value = getProperty(key);

        if (value.equalsIgnoreCase("true")) {
            return true;
        }

        if (value.equalsIgnoreCase("false")) {
            return false;
        }

        throw new IllegalStateException("Invalid boolean configuration for key: " + key);
    }
}