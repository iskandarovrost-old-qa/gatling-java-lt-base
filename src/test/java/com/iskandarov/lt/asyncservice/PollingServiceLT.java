package com.iskandarov.lt.asyncservice;



import com.iskandarov.lt.commonLT.Profiles;
import io.gatling.javaapi.core.CoreDsl;
import io.gatling.javaapi.core.FeederBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class PollingServiceLT extends Simulation {
    FeederBuilder<String> payloadFeeder = CoreDsl.csv("data/asyncservice/Payloads.txt").circular();


    private static final HttpProtocolBuilder httpProtocol = http
            .baseUrl(Config.baseUrl) // setup in Config
            .acceptHeader("application/json")
            .contentTypeHeader("application/x-www-form-urlencoded");

    {
        setUp(
                scenario("startTaskCheck").feed(payloadFeeder).forever().on(
                        exec(http("startTask")
                                .post("/api/PollingAsync/startTask")
                                .body(StringBody("#{payload}"))
                                .check(status().is(202),
                                        header("Location").saveAs("polingUrl"))
                                .asJson()).pause(1)
                        .exec(Utility.pollingWithGroup("#{polingUrl}",20,100))
                        .exec( //and check that all the tasks succeded
                                http("check_all_tasks_finished").get("#{polingUrl}")
                                .check(status().is(200), substring("#{payload}").exists())
                        ))
                       .injectClosed(Profiles.endlessStepProfile(10,100,10))

        ).protocols(httpProtocol).maxDuration(Config.testDuration);
    }
}
