package com.iskandarov.lt.ncode;

import org.apache.commons.lang3.RandomStringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static java.util.Objects.nonNull;

public class Config {

    static Properties prop;
    //necessary static proprs
    protected static String baseUrl;

    static {
        //load applicaton.properties from classpath
        prop = new Properties();
        // Load file from the classpath
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) {
                System.out.println("Unable to find properties config file");
            }

            prop.load(input);

        } catch (IOException ex) {
            ex.printStackTrace();
        }


        // set necessary static properties
        baseUrl = getProperty("loadtest.BaseUrl");
    }
    protected static String getSomeToken(){
        return RandomStringUtils.random(32, "0123456789ABCDEF");
    }

    protected static String getApiKey(){
        return "qazWSXedc";
    }

    protected static String getProperty(String propertyName){
        String propertiesProp = prop.getProperty(propertyName);
        String environmentProp = System.getenv(propertyName);


        if (nonNull(environmentProp) && !environmentProp.isEmpty())
            return environmentProp;

        if (nonNull(propertiesProp) && !propertiesProp.isEmpty())
            return propertiesProp;

        return "http://localhost:80"; //by default
    }
}
