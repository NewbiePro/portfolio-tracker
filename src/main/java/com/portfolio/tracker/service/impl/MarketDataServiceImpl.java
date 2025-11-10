package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.common.constant.BigDecimalConstants;
import com.portfolio.tracker.common.enums.OptionType;
import com.portfolio.tracker.common.util.TimeUtils;
import com.portfolio.tracker.domain.entity.Option;
import com.portfolio.tracker.domain.entity.Security;
import com.portfolio.tracker.domain.entity.Stock;
import com.portfolio.tracker.infra.marketdata.MarketDataProvider;
import com.portfolio.tracker.common.helper.EuropeanOptionCalculator;
import com.portfolio.tracker.service.MarketDataService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class MarketDataServiceImpl implements MarketDataService {

    private final MarketDataProvider marketDataProvider;

    public MarketDataServiceImpl(MarketDataProvider marketDataProvider) {
        this.marketDataProvider = marketDataProvider;
    }

    public BigDecimal getMarketPrice(Security security) {
        return security instanceof Stock ?
                getMarketPriceForStock((Stock) security) :
                getMarketPriceForOption((Option) security);
    }

    public BigDecimal getMarketPriceForStock(Stock stock) {
        return marketDataProvider
                .getPrice(stock.getTicker())
                .setScale(BigDecimalConstants.SCALE, BigDecimalConstants.ROUNDING_MODE);
    }

    public BigDecimal getMarketPriceForOption(Option option) {
        // prepare data
        String underlyingTicker = option.getUnderlyingTicker();
        MarketDataProvider.StaticStockParams staticStockParams = marketDataProvider.getStockParams(underlyingTicker);
        double currentStockPrice = marketDataProvider.getPrice(option.getUnderlyingTicker()).doubleValue();
        double timeToMaturity = TimeUtils.getTimeToMaturity(option.getMaturity());
        double strikePrice = option.getStrike().doubleValue();
        double sigma = staticStockParams.getSigma().doubleValue();

        // calculating option price
        BigDecimal optionMarketPrice = null;


        if (OptionType.CALL.getCode() == option.getType()) {
            double callPrice = EuropeanOptionCalculator.calculateCall(
                    currentStockPrice,
                    strikePrice,
                    timeToMaturity,
                    sigma
            );
            optionMarketPrice = BigDecimal.valueOf(callPrice);
        } else if (OptionType.PUT.getCode() == option.getType()) {
            double putPrice = EuropeanOptionCalculator.calculatePut(
                    currentStockPrice,
                    strikePrice,
                    timeToMaturity,
                    sigma
            );
            optionMarketPrice = BigDecimal.valueOf(putPrice);
        }
        return optionMarketPrice == null ?
                BigDecimal.ZERO :
                optionMarketPrice.setScale(BigDecimalConstants.SCALE, BigDecimalConstants.ROUNDING_MODE);
    }
}
