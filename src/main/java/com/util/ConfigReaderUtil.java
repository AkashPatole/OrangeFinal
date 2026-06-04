package com.util;

import java.io.FileInputStream;
import java.util.Properties;

import org.apache.logging.log4j.Logger;

public class ConfigReaderUtil {

    private static final Logger log = LoggerUtil.getLogger(ConfigReaderUtil.class);
    private static Properties prop;

    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(
                "src/test/resources/properties/config.properties");
            prop.load(fis);
            log.info("config.properties loaded successfully");
        } catch (Exception e) {
            log.error("Failed to load config.properties: {}", e.getMessage(), e);
            throw new RuntimeException("config.properties could not be loaded", e);
        }
    }

    private ConfigReaderUtil() {}

    public static String get(String key) {
        String value = prop.getProperty(key);
        if (value == null) {
            log.warn("Property '{}' not found in config.properties", key);
        }
        return value;
    }

    public static String get(String key, String defaultValue) {
        return prop.getProperty(key, defaultValue);
    }

    public static Properties getProperties() {
        return prop;
    }
}
