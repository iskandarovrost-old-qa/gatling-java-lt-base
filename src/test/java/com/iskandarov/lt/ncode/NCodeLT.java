package com.iskandarov.lt.ncode;

import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;

public class NCodeLT extends Simulation {
    private static final HttpProtocolBuilder httpProtocol = http
            .baseUrl("http://localhost:8080")
            .acceptHeader("application/json")
            .contentTypeHeader("application/x-www-form-urlencoded"); // Поменяйте на свой URL


    // Обязательный блок инициализации теста
    {
        setUp(
                Scenarios.loginActionForever("foreveraction").injectOpen(atOnceUsers(10)),

                // we think the API is used to log in, do service single action and logout by some clients
                Scenarios.loginActionLogout("singleaction").injectClosed(
                        incrementConcurrentUsers(5)      // Increase level by 5 users each time
                                .times(5)                   // Repeat this increase 5 times
                                .eachLevelLasting(10)       // Stay at each user level for 10 seconds
                                .separatedByRampsLasting(5) // Ramp between levels over 5 seconds
                                .startingFrom(10)
                )

        ).protocols(httpProtocol).maxDuration(200);
    }


    @Override
    public void before(){
        super.before();
        //start mock for the external auth server
        ExternalServerMock.startMockServer(8888);
    }

    @Override
    public void after() {
        super.after();
        //stop the mock server
        ExternalServerMock.stopMockServer();

    }
}
