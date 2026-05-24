package com.iskandarov.lt;

import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static io.gatling.javaapi.core.CoreDsl.scenario;
import static io.gatling.javaapi.http.HttpDsl.http;

public class ArticleParser extends Simulation {

    //load profile settings
    private static final int vu = Integer.getInteger("vu", 1);


    //main host connection setup
    private static final HttpProtocolBuilder httpProtocol = http.baseUrl("https://api-ecomm.gatling.io")
            .acceptHeader("application/json")
            .userAgentHeader(
                    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36");


    // here comes the load Scenario for the endpoint
    private static final ScenarioBuilder articleParseScenario = scenario("ParseArticle").exec(http("Session").get("/session"));

    {
        setUp(
                articleParseScenario.injectOpen(atOnceUsers(vu))
        );
    }

}
