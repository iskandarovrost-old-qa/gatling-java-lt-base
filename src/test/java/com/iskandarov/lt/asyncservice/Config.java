package com.iskandarov.lt.asyncservice;

import com.iskandarov.lt.commonLT.BaseConfig;

class Config extends BaseConfig {
    static String appPropsPrefix = "loadtest.asyncservice.";

    static String baseUrl = getProperty(appPropsPrefix+"baseUrl");
    static long testDuration = 200;// 200 seconds to run the test


}
