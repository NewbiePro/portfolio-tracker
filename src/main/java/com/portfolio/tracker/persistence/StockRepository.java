package com.portfolio.tracker.persistence;

import com.portfolio.tracker.common.constant.SecurityDBFieldConstants;
import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.entity.Stock;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class StockRepository {

    private final ConsoleLogger consoleLogger;
    public StockRepository(ConsoleLogger consoleLogger, JdbcTemplate jdbcTemplate) {
        this.consoleLogger = consoleLogger;
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    public Optional<Stock> findByTicker(String ticker) {
        String sql = "SELECT ID, TICKER, NAME, CREATED_TIME, UPDATED_TIME FROM STOCK WHERE ticker = ?";
        try {
            Stock res = jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> {
                        Stock stock = new Stock();
                        stock.setId(rs.getLong(SecurityDBFieldConstants.ID));
                        stock.setId(rs.getLong(SecurityDBFieldConstants.ID));
                        stock.setTicker(rs.getString(SecurityDBFieldConstants.TICKER));
                        stock.setName(rs.getString(SecurityDBFieldConstants.NAME));

                        stock.setCreatedTime(rs.getTimestamp(SecurityDBFieldConstants.CREATED_TIME).toLocalDateTime());
                        stock.setUpdatedTime(rs.getTimestamp(SecurityDBFieldConstants.UPDATED_TIME).toLocalDateTime());
                        return stock;
                    },
                    ticker
            );
            consoleLogger.debugPrintln("resolve ticker successfully " + ticker);
            return Optional.of(res);
        } catch (Exception e) {
            consoleLogger.errorPrintln("[ERROR] fail resolving ticker " + ticker);
            return Optional.empty();
        }


    }

}
