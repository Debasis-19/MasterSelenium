package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    public static Properties properties;
    public static FileInputStream fileInputStream;
    public static Properties readProperties(){
        properties = new Properties();
        try {
            fileInputStream = new FileInputStream(new File(System.getProperty("user.dir") + "/src/test/resources/configs/application.properties"));
            properties.load(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return properties;
    }
    public static String getEmail(){
        return readProperties().getProperty("email");
    }
    public static String getPassword(){
        return readProperties().getProperty("password");
    }
}
