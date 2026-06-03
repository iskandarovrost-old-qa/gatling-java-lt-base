package com.iskandarov.lt.commonLT;

import org.apache.commons.lang3.RandomStringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static java.util.Objects.nonNull;

public abstract class BaseConfig {

    static Properties prop;

    static {
        //load applicaton.properties from classpath
        prop = new Properties();
        // Load file from the classpath
        try (InputStream input = BaseConfig.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                System.out.println("Unable to find properties config file");
            }

            prop.load(input);

        } catch (IOException ex) {
            ex.printStackTrace(); //
        }

    }


    protected static String getProperty(String propertyName){
        String propertiesProp = prop.getProperty(propertyName);
        String environmentProp = System.getenv(propertyName);


        if (nonNull(environmentProp) && !environmentProp.isEmpty())
            return environmentProp;

        if (nonNull(propertiesProp) && !propertiesProp.isEmpty())
            return propertiesProp;

        return ""; //by default
    }
}
