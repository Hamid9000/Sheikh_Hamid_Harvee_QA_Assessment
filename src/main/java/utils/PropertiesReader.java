package utils;

import java.io.InputStream;
import java.util.Properties;

public class PropertiesReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = PropertiesReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("Config file not found");
            }

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Unable to load config", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}