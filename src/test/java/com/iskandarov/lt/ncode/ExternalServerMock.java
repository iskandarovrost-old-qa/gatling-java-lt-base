package com.iskandarov.lt.ncode;

import com.github.tomakehurst.wiremock.WireMockServer;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class ExternalServerMock {

    static WireMockServer wireMockServer;
    static boolean isStarted = false;


    public static void startMockServer(int serverPort){
        try {

            wireMockServer = new WireMockServer(serverPort);
            wireMockServer.addStubMapping(
                    post(urlMatching("/auth"))
                            .willReturn(ok().withBody(""))
                            .build()
            );
            wireMockServer.addStubMapping(
                    post(urlMatching("/doAction"))
                            .willReturn(ok().withBody(""))
                            .build()
            );

            wireMockServer.start();
            isStarted = true;
            System.out.println("wiremock started");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void stopMockServer(){
        if (isStarted){
            wireMockServer.stop();
            System.out.println("wiremock stopped");
        }
    }
}
