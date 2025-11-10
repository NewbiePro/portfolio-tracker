package com.portfolio.tracker.infra.marketdata;

import com.portfolio.tracker.common.constant.BigDecimalConstants;
import com.portfolio.tracker.common.enums.SimulatedStaticStockParams;
import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.infra.event.EventPublisher;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import static java.lang.Math.sqrt;


@Component
public class MarketDataProvider {
    private final Map<String, BigDecimal> currentPrices = new ConcurrentHashMap<>();
    private final Map<String, StaticStockParams> stockParams = new ConcurrentHashMap<>();
    private final AtomicBoolean running = new AtomicBoolean(false);
    // delay between 0.5-2s
    private static final long MIN_DELAY_MILLIS = 500;
    private static final long MAX_DELAY_MILLIS = 2000;
    private static final AtomicLong LAST_DELAY = new AtomicLong(MIN_DELAY_MILLIS);
    private final AtomicInteger cnt = new AtomicInteger(0);
    private final ConsoleLogger consoleLogger;
    private final EventPublisher<Map<String, BigDecimal>> marketDataPublisher;
    public MarketDataProvider(ConsoleLogger consoleLogger,
                              @Qualifier("marketDataPublisher") EventPublisher<Map<String, BigDecimal>> marketDataPublisher) {
        this.consoleLogger = consoleLogger;
        this.marketDataPublisher = marketDataPublisher;
    }

    @PostConstruct
    public void init() {
        SimulatedStaticStockParams[] simulatedMarketDatumStatics = SimulatedStaticStockParams.values();
        for (SimulatedStaticStockParams simulatedMarketDataStatic : simulatedMarketDatumStatics) {
            registerStock(simulatedMarketDataStatic.getTicker(),
                    simulatedMarketDataStatic.getInitialPrice(),
                    simulatedMarketDataStatic.getMu(),
                    simulatedMarketDataStatic.getSigma());
        }

    }

    public void registerStock (String ticker, BigDecimal initialPrice, BigDecimal mu, BigDecimal sigma){
        currentPrices.put(ticker, initialPrice.setScale(BigDecimalConstants.SCALE, BigDecimalConstants.ROUNDING_MODE));
        stockParams.put(ticker, new StaticStockParams(mu, sigma));
    }

    public void start() {
        if (!running.compareAndSet(false, true)) {
            return;
        }
        scheduleNext();
    }

    private void scheduleNext() {
        long delay = (long) (MIN_DELAY_MILLIS + new Random().nextDouble() * (MAX_DELAY_MILLIS - MIN_DELAY_MILLIS));
        consoleLogger.debugPrintln("Next update in " + delay + "ms");
        new Thread(() -> {
            try {
                updateRandomPrices();
                LAST_DELAY.set(delay);
                Thread.sleep(delay);
            } catch (Exception e) {
                consoleLogger.errorPrintln("Error in updateRandomPrices: " + e.getMessage());
            } finally {
                scheduleNext();
            }
        }).start();
    }

    public void updateRandomPrices() {
        if (currentPrices.isEmpty()) {
            return;
        }
        consoleLogger.infoPrintln("## " + cnt.incrementAndGet() + " Market Data Update");
        int totalStock = currentPrices.size();
        // randomly pick a bundle of tickers to change price (1～size of stock)
        int numberToUpdate = new Random().nextInt(totalStock) + 1;
        List<String> tickers = new ArrayList<>(currentPrices.keySet());
        Collections.shuffle(tickers);
        List<String> selectedTickers = tickers.subList(0, numberToUpdate);

        selectedTickers.forEach(ticker -> {
            // 1- get old price
            BigDecimal oldPrice = currentPrices.get(ticker);
            // 2- get new price
            BigDecimal newPrice = simulateNextPrice(
                    oldPrice,
                    stockParams.get(ticker).getMu(),
                    stockParams.get(ticker).getSigma(),
                    LAST_DELAY.longValue() / 1000.0,
                    new Random());
            // 3- update price to cache
            currentPrices.put(ticker, newPrice);
            consoleLogger.infoPrintln(ticker + " change to " + newPrice + " from " + oldPrice);

        });
        // 4- publish current prices
        marketDataPublisher.publish(Collections.unmodifiableMap(currentPrices));
    }

    /**
     * Simulate next price
     * @param currentPrice current price S
     * @param mu expected return on the stock μ (Static Field)
     * @param sigma annualized standard deviation of the stock σ (Static Field)
     * @param deltaTimeSeconds time delta
     * @param random random
     * @return next price
     */
    public BigDecimal simulateNextPrice (BigDecimal currentPrice,
                                         BigDecimal mu,
                                         BigDecimal sigma,
                                         double deltaTimeSeconds,
                                         Random random){
        // 1- timeFraction = deltaTime / totalSeconds
        double totalSeconds = 7257600.00;
        BigDecimal timeFraction = new BigDecimal(deltaTimeSeconds / totalSeconds);
        BigDecimal sqTTimeFraction = BigDecimal.valueOf(sqrt(timeFraction.doubleValue()));

        // 2- epsilon ~ N(0,1)
        double epsilon = random.nextGaussian();


        // 3- ΔS / S = μ Δt + σ ε √Δt
        BigDecimal drift = mu.multiply(timeFraction);
        BigDecimal diffusion = sigma.multiply(BigDecimal.valueOf(epsilon))
                .multiply(sqTTimeFraction);
        BigDecimal deltaS = currentPrice.multiply(drift.add(diffusion));
        BigDecimal nextPrice = currentPrice.add(deltaS);

        // 4- default to 0 if simulated price is below 0
        if (nextPrice.compareTo(BigDecimal.ZERO) < 0) {
            nextPrice = BigDecimal.ZERO;
        }
        return nextPrice.setScale(BigDecimalConstants.SCALE, BigDecimalConstants.ROUNDING_MODE);
    }
    public BigDecimal getPrice(String ticker) {
        return currentPrices.getOrDefault(ticker, BigDecimal.ZERO);
    }
    public StaticStockParams getStockParams(String ticker) {
        return stockParams.getOrDefault(ticker, null);
    }

    /**
     * Static Stock Params
     */
    public static class StaticStockParams {
        final BigDecimal mu;
        final BigDecimal sigma;

        private StaticStockParams(BigDecimal mu, BigDecimal sigma) {
            this.mu = mu;
            this.sigma = sigma;
        }

        public BigDecimal getMu() {
            return mu;
        }

        public BigDecimal getSigma() {
            return sigma;
        }
    }
}
