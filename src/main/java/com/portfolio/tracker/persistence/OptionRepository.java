package com.portfolio.tracker.persistence;

import com.portfolio.tracker.common.constant.SecurityDBFieldConstants;
import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.domain.entity.Option;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class OptionRepository {
    private final ConsoleLogger consoleLogger;

    public OptionRepository(ConsoleLogger consoleLogger, JdbcTemplate jdbcTemplate) {
        this.consoleLogger = consoleLogger;
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    public Optional<Option> findByTicker(String ticker) {
        String sql = "SELECT ID, TICKER, NAME, UNDERLYING_TICKER, TYPE, STRIKE, MATURITY, CREATED_TIME, UPDATED_TIME"
                + " FROM OPTION WHERE TICKER = ? ";
        try {
            Option res = jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> {
                        Option option = new Option();
                        option.setId(rs.getLong(SecurityDBFieldConstants.ID));
                        option.setTicker(rs.getString(SecurityDBFieldConstants.TICKER));
                        option.setName(rs.getString(SecurityDBFieldConstants.NAME));

                        option.setUnderlyingTicker(rs.getString(SecurityDBFieldConstants.Option.UNDERLYING_TICKER));
                        option.setType(rs.getInt(SecurityDBFieldConstants.Option.TYPE));
                        option.setStrike(rs.getBigDecimal(SecurityDBFieldConstants.Option.STRIKE));
                        option.setMaturity(rs.getDate(SecurityDBFieldConstants.Option.MATURITY));

                        option.setCreatedTime(rs.getTimestamp(SecurityDBFieldConstants.CREATED_TIME).toLocalDateTime());
                        option.setUpdatedTime(rs.getTimestamp(SecurityDBFieldConstants.UPDATED_TIME).toLocalDateTime());
                        return option;
                    },
                    ticker);
            consoleLogger.debugPrintln("resolve ticker successfully " + ticker );
            return Optional.of(res);
        } catch (Exception e) {
            consoleLogger.errorPrintln("[ERROR] fail resolving ticker" + ticker );
            return Optional.empty();
        }

    }
}
