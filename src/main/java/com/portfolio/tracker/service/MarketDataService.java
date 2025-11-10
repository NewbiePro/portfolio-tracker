package com.portfolio.tracker.service;

import com.portfolio.tracker.domain.entity.Security;

import java.math.BigDecimal;

public interface MarketDataService {
    BigDecimal getMarketPrice(Security security);
}
