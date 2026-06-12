package com.iskandarov.lt.commonLT;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;

public class DirectGraphiteSender {
    final static String host = BaseConfig.getProperty("loadtest.graphite.custom.host");
    final static int port = Integer.parseInt(
            BaseConfig.getProperty("loadtest.graphite.custom.port"));


    public static void sendMetricDirectly(String metricPath, double value) {
        long timestamp = System.currentTimeMillis() / 1000;
        String payload = metricPath +" "+ value +" "+ timestamp +"\n";

        try (Socket socket = new Socket(host, port);
             OutputStream os = socket.getOutputStream();
             PrintWriter writer = new PrintWriter(os, true)) {

            writer.print(payload);

        } catch (Exception e) {

            System.err.printf("[GRAPHITE ERROR] Failed to send metric %s: %s%n", metricPath, e.getMessage());
        }
    }
}
