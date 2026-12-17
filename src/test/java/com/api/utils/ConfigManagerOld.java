package com.api.utils;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigManagerOld {
    // to read properties from config.properties
private static Properties properties = new Properties();

private ConfigManagerOld(){
    //private constructor
}
static {
    // Load the properties
    // static block it will be executed once during class loading time
    File configFile = new File("src/test/resources/config/config.properties");
    FileReader fileReader = null;
    try {
        fileReader = new FileReader(configFile);
        properties.load(fileReader);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }

}

    public static String getProperty(String key) throws IOException {

        return properties.getProperty(key);

    }
}
