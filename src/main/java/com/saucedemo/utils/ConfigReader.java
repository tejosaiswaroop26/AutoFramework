package com.saucedemo.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "src/main/resources/config.properties";

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties: " + e.getMessage());
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) throw new RuntimeException("Property '" + key + "' not found in config.properties");
        return value.trim();
    }

    public static String getBaseUrl()        { return get("base.url"); }
    public static String getBrowser()        { return get("browser"); }
    public static int getImplicitWait()      { return Integer.parseInt(get("implicit.wait")); }
    public static int getExplicitWait()      { return Integer.parseInt(get("explicit.wait")); }
    public static int getPageLoadTimeout()   { return Integer.parseInt(get("page.load.timeout")); }
    public static String getValidUsername()  { return get("valid.username"); }
    public static String getValidPassword()  { return get("valid.password"); }
    public static String getLockedUsername() { return get("locked.username"); }
    public static String getProblemUsername(){ return get("problem.username"); }
}
