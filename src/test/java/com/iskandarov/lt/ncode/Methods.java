package com.iskandarov.lt.ncode;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.exec.Executable;
import io.gatling.javaapi.http.RequestWithBodyActionBuilder;

import static io.gatling.javaapi.core.CoreDsl.StringBody;
import static io.gatling.javaapi.core.CoreDsl.exec;
import static io.gatling.javaapi.http.HttpDsl.http;

public class Methods {
    public static Executable login (String actionName, String token, String apiKey){
        return http(actionName)
                .post("/endpoint")
                .queryParam("token", token)
                .queryParam("action", "LOGIN")
                .header("x-api-key", apiKey)// Поменяйте на ваш /endpoint
                .body(StringBody("{}")).asJson();
    }

    public static Executable logout(String actionName, String token, String apiKey){
        return http(actionName)
                .post("/endpoint")
                .queryParam("token", token)
                .queryParam("action", "LOGOUT")
                .header("x-api-key", apiKey)// Поменяйте на ваш /endpoint
                .body(StringBody("{}")).asJson();
    }
    public static Executable action (String actionName, String token, String apiKey){
        return http(actionName)
                .post("/endpoint")
                .queryParam("token", token)
                .queryParam("action", "ACTION")
                .header("x-api-key", apiKey)// Поменяйте на ваш /endpoint
                .body(StringBody("{}")).asJson();
    }
}
