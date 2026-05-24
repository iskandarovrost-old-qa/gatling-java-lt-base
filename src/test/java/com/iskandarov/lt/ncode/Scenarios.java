package com.iskandarov.lt.ncode;

import io.gatling.javaapi.core.CoreDsl;
import io.gatling.javaapi.core.ScenarioBuilder;
import org.apache.commons.lang3.RandomStringUtils;

import static io.gatling.javaapi.core.CoreDsl.exec;

public class Scenarios {
    protected static ScenarioBuilder loginActionLogout(String scenarioName){

        String apiKey = Config.getApiKey();

        return CoreDsl.scenario(scenarioName).feed(Feeders.userToken())
                .exec(Methods.login(scenarioName+": login", "#{userToken}", apiKey)).pause(1)
                .exec(Methods.action(scenarioName+": action", "#{userToken}", apiKey))
                .exec(Methods.logout(scenarioName+": logout", "#{userToken}", apiKey));

    }

    protected static ScenarioBuilder loginActionForever(String scenarioName){

        String apiKey = Config.getApiKey();

        return CoreDsl.scenario(scenarioName).feed(Feeders.userToken())
                .exec(Methods.login(scenarioName+": login", "#{userToken}", apiKey)).pause(1)
                .forever().on(exec(
                        Methods.action(scenarioName+": action", "#{userToken}", apiKey)).pace(0,1));


    }
}
