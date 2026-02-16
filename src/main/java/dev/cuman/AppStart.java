package dev.cuman;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


@Component
public class AppStart {

    private final ConsoleIn consoleIn;
    private Thread runTread;

    public AppStart(ConsoleIn consoleIn) {
        this.consoleIn = consoleIn;
    }

    @PostConstruct
    public void PostConstruct() {
        this.runTread = new Thread(() -> {
            consoleIn.startApp();
        });
        runTread.start();
    }

    @PreDestroy
    public void PreDestroy() {
        runTread.interrupt();
        consoleIn.endApp();
    }
}