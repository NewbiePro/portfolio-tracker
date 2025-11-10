package com.portfolio.tracker.infra.event.portfolio;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.bo.Portfolio;
import com.portfolio.tracker.infra.event.EventSubscriber;
import com.portfolio.tracker.service.PrettyPrintService;


public class PortfolioSubscriber implements EventSubscriber<Portfolio> {
    private final ConsoleLogger consoleLogger;
    private final PrettyPrintService prettyPrintService;

    public PortfolioSubscriber(ConsoleLogger consoleLogger, PrettyPrintService prettyPrintService) {
        this.consoleLogger = consoleLogger;
        this.prettyPrintService = prettyPrintService;
    }
    @Override
    public void onEvent(Portfolio portfolio) {
        consoleLogger.debugPrintln("\n[PortfolioSubscriber]");
        consoleLogger.debugPrintln("Subscribing "+ portfolio +" to update");
        prettyPrintService.prettyPrint(portfolio);
    }
}
