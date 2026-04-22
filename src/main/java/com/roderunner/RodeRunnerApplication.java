package com.roderunner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Rode Runner — Spring Boot entry point.
 * Static game files (index.html, game.js, styles.css) are served automatically
 * from src/main/resources/static/ by Spring Boot's built-in resource handler.
 *
 * Start: mvn spring-boot:run
 * The game is then available at http://localhost:8080
 */
@SpringBootApplication
public class RodeRunnerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RodeRunnerApplication.class, args);
    }
}
