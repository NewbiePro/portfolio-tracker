package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.bo.Portfolio;
import com.portfolio.tracker.domain.bo.PositionValue;
import com.portfolio.tracker.service.PrettyPrintService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class PrettyPrintServiceImpl implements PrettyPrintService {

    private final ConsoleLogger consoleLogger;

    public PrettyPrintServiceImpl(ConsoleLogger consoleLogger) {
        this.consoleLogger = consoleLogger;
    }

    @Override
    public void prettyPrint(Portfolio portfolio) {
        consoleLogger.debugPrintln("\n[Pretty Print]");
        consoleLogger.infoPrintln("\n## Portfolio");
        int col1 = 25;
        int col2 = 15;
        int col3 = 15;
        int col4 = 20;
        // %-25s %15s %15s %20s%n
        String rowFormat = "%-" + col1 + "s %" + col2 + "s %" + col3 + "s %" + col4 + "s%n";
        int totalWidth = getWidthLength(col1, col2, col3, col4);
        // Header
        consoleLogger.infoPrintf(rowFormat, "Symbol", "Price", "Qty", "Value");
        // Separator Line
        consoleLogger.infoPrintln(repeat("-", totalWidth));
        // Position Values
        List<PositionValue> positionValues = portfolio.getPositionValues();
        for (PositionValue positionValue : positionValues) {
            consoleLogger.infoPrintf(rowFormat,
                    positionValue.getPosition().getSecurity().getTicker(),
                    positionValue.getPrice(),
                    positionValue.getPosition().getQty(),
                    positionValue.getValue());
        }
        consoleLogger.infoPrintln(repeat("-", getWidthLength(col1, col2, col3, col4)));
        // Total Portfolio Value
        String totalPortfolioStr = "#Total portfolio";
        int paddingLength = totalWidth - totalPortfolioStr.length();
        consoleLogger.infoPrintf(totalPortfolioStr + "%" + paddingLength + "s%n%n",
                String.format("%.2f", portfolio.getNav()));

    }

    public String repeat(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    public int getWidthLength(int... args) {
        if (args.length == 0) {
            return 0;
        }
        return Arrays.stream(args).sum() + 4;
    }
}
