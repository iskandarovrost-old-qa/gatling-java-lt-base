package com.iskandarov.lt.ncode;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.stream.Stream;

public class Feeders {
    protected static Iterator<Map<String, Object>> userToken()
    {
        // Create a custom sequence on the fly
        return Stream.generate(() -> {
            Map<String, Object> data = new HashMap<>();
            data.put("userToken", RandomStringUtils.random(32, "0123456789ABCDEF"));
            return data;
        }).iterator();
    }
}
