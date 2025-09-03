package com.tjxself.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        try {
            // Use a relative path to locate config.properties
            FileInputStream fis = new FileInputStream("src/main/java/com/tjxself/config/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Failed to load config file: " + e.getMessage());
        }
    }

    public static String get(String key) { // If your config file has browser=chrome, then get("browser") returns "chrome"
        return properties.getProperty(key);
    }

    public static boolean getBoolean(String key) { // If headless=true, then getBoolean("headless") returns true
        return Boolean.parseBoolean(properties.getProperty(key));
    }

    public static int getInt(String key) { // If implicitWait=10, then getInt("implicitWait") returns 10
        return Integer.parseInt(properties.getProperty(key));
    }
}
