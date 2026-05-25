package com.iskandarov.lt.ncode;

import io.gatling.javaapi.core.ClosedInjectionStep;

import static io.gatling.javaapi.core.CoreDsl.incrementConcurrentUsers;

public class Profiles {
    protected static ClosedInjectionStep.Composite stepProfile(int users, int times, int levelDuration){
        return
                incrementConcurrentUsers(users)      // Increase level by 5 users each time
                        .times(times)                   // Repeat this increase 5 times
                        .eachLevelLasting(levelDuration)       // Stay at each user level for 10 seconds
                        .separatedByRampsLasting(levelDuration) // Ramp between levels over 5 seconds
                        .startingFrom(users);

    }
}
