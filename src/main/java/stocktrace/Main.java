package stocktrace;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import stocktrace.logic.ApplicationManager;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(ApplicationManager.class, args);
    }
}