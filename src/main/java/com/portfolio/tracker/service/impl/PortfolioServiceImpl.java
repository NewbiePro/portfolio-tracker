package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.common.constant.BigDecimalConstants;
import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.bo.Portfolio;
import com.portfolio.tracker.domain.bo.Position;
import com.portfolio.tracker.domain.bo.PositionValue;
import com.portfolio.tracker.domain.entity.Option;
import com.portfolio.tracker.domain.entity.Security;
import com.portfolio.tracker.domain.entity.Stock;
import com.portfolio.tracker.infra.event.EventPublisher;
import com.portfolio.tracker.persistence.OptionRepository;
import com.portfolio.tracker.service.PortfolioService;
import com.portfolio.tracker.service.PositionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PortfolioServiceImpl implements PortfolioService {
    private final ConsoleLogger consoleLogger;;
    private final EventPublisher<Portfolio> portfolioPublisher;
    private final PositionService positionService;
    private final OptionRepository optionRepository;

    public PortfolioServiceImpl(ConsoleLogger consoleLogger,
                                @Qualifier("portfolioPublisher") EventPublisher<Portfolio> portfolioPublisher,
                                PositionService positionService, OptionRepository optionRepository) {
        this.consoleLogger = consoleLogger;
        this.portfolioPublisher = portfolioPublisher;
        this.positionService = positionService;
        this.optionRepository = optionRepository;
    }



    @Override
    public void calculatePortfolio(Map<String, BigDecimal> marketData) {
        List<Position> positions = positionService.getPositions();

        if (positions.isEmpty()) {
            throw new IllegalArgumentException("No positions provided");
        }
        consoleLogger.debugPrintln("\nCalculating portfolio................");
        List<PositionValue> positionValues = positions.stream()
                .map(position -> {
                    Security security = position.getSecurity();
                    String ticker = security instanceof Stock ? security.getTicker() :
                            ((Option) security).getUnderlyingTicker();
                    BigDecimal marketPrice = marketData.get(ticker);
                    if (marketPrice == null) {
                        throw new IllegalArgumentException("Market price for " + ticker + " not found");
                    }
                    BigDecimal qty = position.getQty();
                    BigDecimal value = marketPrice.multiply(qty)
                            .setScale(BigDecimalConstants.SCALE, BigDecimalConstants.ROUNDING_MODE);
                    return new PositionValue(position, marketPrice, value);
                }).collect(Collectors.toList());

        BigDecimal nav = positionValues.stream()
                .map(PositionValue::getValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(BigDecimalConstants.SCALE, BigDecimalConstants.ROUNDING_MODE);
        Portfolio portfolio = new Portfolio(positionValues, nav);
        consoleLogger.debugPrintln(portfolio.toString());
        portfolioPublisher.publish(portfolio);
    }


}
