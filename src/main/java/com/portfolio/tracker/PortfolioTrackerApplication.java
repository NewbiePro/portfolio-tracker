package com.portfolio.tracker;

import com.portfolio.tracker.common.config.AppConfig;
import com.portfolio.tracker.service.AppService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class PortfolioTrackerApplication {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        context.registerShutdownHook();

        AppService appService = context.getBean(AppService.class);
        appService.start();

        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            context.close();
        }
    }

}
