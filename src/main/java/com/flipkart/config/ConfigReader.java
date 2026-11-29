package com.flipkart.config;

import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        InputStream input = null;
        try {
            input = ConfigReader.class.getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException(
                    "config.properties was not found on the classpath. " +
                    "Ensure it is located at src/main/resources/config.properties " +
                    "and that src/main/resources is marked as Resources Root."
                );
            }

            properties.load(input);
            System.out.println("Loaded config.properties from classpath.");

        } catch (IOException e) {
            throw new RuntimeException("Unable to read config.properties", e);
        } finally {
            if (input != null) {
                try {
                    input.close();
                } catch (IOException ignored) {
                    // Nothing else to do if closing the configuration stream fails.
                }
            }
        }
    }

    public static String getProperty(String key) {
        String value = System.getProperty(key);

        if (value == null || value.trim().length() == 0) {
            value = properties.getProperty(key);
        }

        if (value == null || value.trim().length() == 0) {
            throw new RuntimeException(
                "Missing configuration property: " + key +
                ". Check src/main/resources/config.properties."
            );
        }

        return value.trim();
    }

    public static int getIntProperty(String key) {
        String value = getProperty(key);

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new RuntimeException(
                "Configuration property '" + key +
                "' must be an integer. Actual value: " + value, e
            );
        }
    }
}
