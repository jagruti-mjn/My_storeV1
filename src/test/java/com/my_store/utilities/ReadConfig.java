package com.my_store.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {

    // Properties object is used to read data from the config.properties file
    Properties properties;

    // Path of the configuration file
    String path = "C:\\Users\\Amol mahajan\\eclipse-workspace\\My_storeV1\\Configuration\\config.properties";

    // Constructor - Loads the config.properties file when the object is created
    public ReadConfig() {

        properties = new Properties();

        try {
            // Open the configuration file
            FileInputStream fis = new FileInputStream(path);

            // Load all key-value pairs into the Properties object
            properties.load(fis);

            // Close the file to free system resources
            fis.close();

        } catch (IOException e) {
            System.out.println("Unable to load configuration file.");
            e.printStackTrace();
        }
    }

    // Returns the application URL from config.properties
    public String getApplicationURL() {

        String value = properties.getProperty("BASEURL");

        if (value != null) {
            return value;
        } else {
            throw new RuntimeException("BASEURL not found in config.properties");
        }
    }

    // Returns the browser name from config.properties
    public String getBrowser() {

        String value = properties.getProperty("BROWSER");

        if (value != null) {
            return value;
        } else {
            throw new RuntimeException("BROWSER not found in config.properties");
        }
    }
}