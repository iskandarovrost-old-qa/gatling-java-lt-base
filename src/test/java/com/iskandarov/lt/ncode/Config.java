package com.iskandarov.lt.ncode;

import org.apache.commons.lang3.RandomStringUtils;

public class Config {

    protected static String getSomeToken(){
        return RandomStringUtils.random(32, "0123456789ABCDEF");
    }

    protected static String getApiKey(){
        return "qazWSXedc";
    }
}
