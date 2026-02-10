// Leonardo Oliveira 991733231
// This file was done using the help of stack overflow https://stackoverflow.com/questions/10954194/start-cmd-by-using-processbuilder

package com.example.assignment1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BrowserLauncher {

    @Bean
    public CommandLineRunner openBrowser() {
        return args -> {
            String url = "http://localhost:8080/";
            System.out.println("BrowserLauncher: opening via Windows start -> " + url);

            try {
                // Wait a moment so the server is fully up
                Thread.sleep(1000);

                // Windows: open default browser
                new ProcessBuilder("cmd", "/c", "start", url).start();
            } catch (Exception e) {
                System.out.println("BrowserLauncher: FAILED: " + e.getMessage());
                e.printStackTrace();
            }
        };
    }
}