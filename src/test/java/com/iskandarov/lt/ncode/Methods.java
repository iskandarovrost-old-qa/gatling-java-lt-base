package com.iskandarov.lt.ncode;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.exec.Executable;
import io.gatling.javaapi.http.RequestWithBodyActionBuilder;

import static io.gatling.javaapi.core.CoreDsl.StringBody;
import static io.gatling.javaapi.core.CoreDsl.exec;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

class Methods {
    static Executable baseAction (String actionID, String actionName, String token, String apiKey){
        return http(actionName)
                .post("/endpoint")
                .queryParam("token", token)
                .queryParam("action", actionID)
                .header("x-api-key", apiKey)//apiKey is required for all the queries to this endpoint
                .body(StringBody("{}")).asJson()
                .check(status().is(200));
    }
    static Executable login (String actionName, String token, String apiKey){
        return baseAction("LOGIN", actionName, token ,apiKey);
    }

    static Executable logout(String actionName, String token, String apiKey){
        return baseAction("LOGOUT", actionName, token ,apiKey);
    }
    static Executable action (String actionName, String token, String apiKey){
        return baseAction("ACTION", actionName, token ,apiKey);

    }
}
