package com.iskandarov.lt.commonLT;

import io.gatling.javaapi.core.ClosedInjectionStep;

import static io.gatling.javaapi.core.CoreDsl.incrementConcurrentUsers;

public class Profiles {
    public static ClosedInjectionStep.Composite stepProfile(int users, int times, int levelDuration){
        return
                incrementConcurrentUsers(users)      // Increase level by 5 users each time
                        .times(times)                   // Repeat this increase 5 times
                        .eachLevelLasting(levelDuration)       // Stay at each user level for 10 seconds
                        .separatedByRampsLasting(levelDuration) // Ramp between levels over 5 seconds
                        .startingFrom(users);

    }
    public static ClosedInjectionStep.Composite endlessStepProfile(int users, int startUsers, int levelDuration){
        return
                incrementConcurrentUsers(users)      // Increase level by 5 users each time
                        .times(10000)                   //
                        .eachLevelLasting(levelDuration)       // Stay at each user level for 10 seconds
                        .separatedByRampsLasting(levelDuration) // Ramp between levels over 5 seconds
                        .startingFrom(startUsers);

    }
    //public static spike
    //public static camel
    //public static classic
}
