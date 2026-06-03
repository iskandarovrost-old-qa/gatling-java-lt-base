package com.iskandarov.lt.ncode;

import com.iskandarov.lt.commonLT.BaseConfig;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static java.util.Objects.nonNull;

// private for ncode tests config
class Config extends BaseConfig {

    static String appPropsPrefix = "loadtest.ncode.";
    static String baseUrl = getProperty(appPropsPrefix+"baseUrl");
    static long testDuration = 200;// 200 seconds to run the test

    protected static String getApiKey(){
        return "qazWSXedc";
    }

    protected static String getSomeToken(){
        return RandomStringUtils.random(32, "0123456789ABCDEF");
    }
}
