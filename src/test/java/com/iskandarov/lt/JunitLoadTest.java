package com.iskandarov.lt;

import io.gatling.app.Gatling;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

//use to run with Junit 'mvn test'. for DEBUG or pipelines
//TODO make here assertions by perfomance
public class JunitLoadTest {
    @Test
    public void runGatlingTest() {
        // TODO get from system variables
        String simulationClassName = BasicSimulation.class.getName();

        // Configure arguments for the Gatling CLI engine
        String[] args = new String[] {
                "--simulation", simulationClassName,
                "--results-folder", "target/gatling-results",
                "--launcher", "junit"
        };

        // Temporarily intercept System.exit to stop Gatling from crashing JUnit
        SecurityManager originalSecurityManager = System.getSecurityManager();

        try {
            System.setSecurityManager(new SecurityManager() {
                @Override
                public void checkExit(int status) {
                    if (status != 0) {
                        throw new RuntimeException("Gatling simulation failed with exit code: " + status);
                    }
                    // Throw an exception for success codes too, preventing JVM termination
                    throw new SecurityException("Intercepted System.exit(" + status + ")");
                }

                @Override
                public void checkPermission(java.security.Permission perm) {
                    // Allow all other standard application execution privileges
                }
            });

            // Hand over execution control directly to the Gatling runner
            Gatling.main(args);

        } catch (SecurityException e) {
            // Expected catch: Gatling finished successfully and tried to terminate the JVM
            System.out.println("Gatling engine completed cleanly. " + e.getMessage());
        } catch (Exception e) {
            // Unexpected catch: Real framework/assertion errors occurred
            fail("Gatling simulation execution crashed: " + e.getMessage());
        } finally {
            // Critical cleanup: Revert back to standard runtime behaviors
            System.setSecurityManager(originalSecurityManager);
        }
    }
}
