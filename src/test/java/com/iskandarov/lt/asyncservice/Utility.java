package com.iskandarov.lt.asyncservice;

import com.iskandarov.lt.commonLT.DirectGraphiteSender;
import io.gatling.javaapi.core.ChainBuilder;

import java.time.Duration;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;


class Utility {

    static ChainBuilder polling(String pollingURL, long maxDurationSec, long periodMillis, boolean writeToConsole) {
        // record the start time in millis
        return exec(session -> session.set("startTime", System.currentTimeMillis()))
                // variable for status monitoring
                .exec(session -> session.set("currentStatus", 0))

                // as long as status 200 reached but not more than maxDuratioin seconds
                .asLongAsDuring((session -> session.getInt("currentStatus") != 200),maxDurationSec).on(
                        exec(http("Check task status")
                                .get(pollingURL)
                                .check(//set the var
                                        status().saveAs("currentStatus")
                                )
                        )
                                // pause in millis!
                                .pause(Duration.ofMillis(periodMillis))
                )

                // log times
                .exec(session -> {
                    long startTime = session.getLong("startTime");
                    long endTime = System.currentTimeMillis();
                    long totalDurationMs = endTime - startTime;
                    long currentStatus = session.getInt("currentStatus");

                    //Directly send to graphite
                    DirectGraphiteSender.sendMetricDirectly("gatling.async.wait_time", totalDurationMs);
                    DirectGraphiteSender.sendMetricDirectly("gatling.async.final_status." + currentStatus, 1);
                   if (writeToConsole) {
                       System.out.printf("=== [GATLING INFO] Ended with code %1$s TIme: %2$s millis ===%n", currentStatus, totalDurationMs);
                   }

                    return session;
                });
    }
    static ChainBuilder polling(String pollingURL, long maxDurationSec, long periodMillis) {
        return polling(pollingURL,maxDurationSec,periodMillis,true);
    }

    static ChainBuilder pollingWithGroup(String pollingURL, long maxDurationSec, long periodMillis)
    {
       return group("Async_Wait_Time").on(polling(pollingURL,maxDurationSec, periodMillis, false));
    }
}
