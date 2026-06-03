package com.iskandarov.lt.ncode;

import com.iskandarov.lt.commonLT.Profiles;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;

public class NCodeLT extends Simulation {
    private static final HttpProtocolBuilder httpProtocol = http
            .baseUrl(Config.baseUrl)
            .acceptHeader("application/json")
            .contentTypeHeader("application/x-www-form-urlencoded"); // specify the SUT URL


    // necessary
    {
        setUp(
                Scenarios.loginActionForever("foreveraction").injectOpen(atOnceUsers(10)),
                // we think the API is used to log in, do service single action and logout by some clients
                Scenarios.loginActionLogout("singleaction").injectClosed(Profiles.stepProfile(10,10,10)

                )

        ).protocols(httpProtocol).maxDuration(Config.testDuration);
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
