package com.portfolio.tracker.common.logging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConsoleLogger {

    @Value("${console.debug.enabled}")
    private boolean debugEnabled;

    public void debugPrintln(String message){
        if (debugEnabled) {
            System.out.println(message);
        }
    }

    public void infoPrintln(String message){
        System.out.println( message);
    }

    public void infoPrintf(String format, Object... args) {
        System.out.printf(format, args);
    }

    public void errorPrintln(String message){
        System.out.println( message);
    }

}
