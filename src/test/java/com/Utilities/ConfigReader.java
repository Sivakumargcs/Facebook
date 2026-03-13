package com.Utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    public static Properties initProp() {

        Properties prop = new Properties();

        try {

            FileInputStream ip = new FileInputStream(
                    System.getProperty("user.dir")
                            + "/src/test/resources/config.properties");

            prop.load(ip);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return prop;
    }
}