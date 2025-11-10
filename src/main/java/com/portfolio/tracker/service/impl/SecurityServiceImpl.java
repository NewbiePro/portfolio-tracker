package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.bo.Position;
import com.portfolio.tracker.domain.dto.PositionCSVRecord;
import com.portfolio.tracker.domain.entity.Security;
import com.portfolio.tracker.persistence.OptionRepository;
import com.portfolio.tracker.persistence.StockRepository;
import com.portfolio.tracker.service.SecurityService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SecurityServiceImpl implements SecurityService {
    private final StockRepository stockRepository;
    private final OptionRepository optionRepository;
    private final ConsoleLogger consoleLogger;

    public SecurityServiceImpl(StockRepository stockRepository, OptionRepository optionRepository, ConsoleLogger consoleLogger) {
        this.stockRepository = stockRepository;
        this.optionRepository = optionRepository;
        this.consoleLogger = consoleLogger;
    }


    @Override
    public List<Position> resolveSecuritiesCSVRecords(List<PositionCSVRecord> positionCSVRecords) {
        if (positionCSVRecords.isEmpty()) {
            throw new IllegalArgumentException("No position csv records");
        }
        consoleLogger.debugPrintln("\n[Resolving securities from csv records]");
        List<Position> positions = positionCSVRecords.stream()
                .map(positionCSVRecord -> {
                    Security security = findSecurityByTicker(positionCSVRecord.getSymbol());
                    BigDecimal qty = positionCSVRecord.getQty();
                    return new Position(security, qty);
                })
                .collect(Collectors.toList());
        positions.forEach(position -> consoleLogger.debugPrintln(position.toString()));
        return positions;
    }

    public Security findSecurityByTicker(String ticker) {
        return isOption(ticker)
                ? optionRepository.findByTicker(ticker).orElse(null)
                : stockRepository.findByTicker(ticker).orElse(null);
    }

    public boolean isOption(String ticker) {
        if (ticker.isEmpty()) {
            return false;
        }
        String upper = ticker.toUpperCase();
        return upper.endsWith("-C") || upper.endsWith("-P");
    }
}
