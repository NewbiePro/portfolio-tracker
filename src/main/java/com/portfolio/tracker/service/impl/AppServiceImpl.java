package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.infra.marketdata.MarketDataProvider;
import com.portfolio.tracker.service.AppService;
import com.portfolio.tracker.service.PositionService;
import org.springframework.stereotype.Service;

@Service
public class AppServiceImpl implements AppService {
    private final PositionService positionService;
    private final MarketDataProvider marketDataProvider;

    public AppServiceImpl(PositionService positionService, MarketDataProvider marketDataProvider) {
        this.positionService = positionService;
        this.marketDataProvider = marketDataProvider;
    }

    @Override
    public void start() {
        positionService.loadPositions();
        marketDataProvider.start();
    }
}
