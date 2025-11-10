package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.PortfolioTrackerApplication;
import com.portfolio.tracker.common.logging.ConsoleLogger;
import com.portfolio.tracker.common.util.CsvUtils;
import com.portfolio.tracker.domain.dto.PositionCSVRecord;
import com.portfolio.tracker.service.CsvService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class CsvServiceImpl implements CsvService {
    private final ConsoleLogger consoleLogger;

    @Value("${csv.file-path}")
    private String csvFilePath;
    public CsvServiceImpl(ConsoleLogger consoleLogger) {
        this.consoleLogger = consoleLogger;
    }

    @Override
    public List<PositionCSVRecord> loadPositionsFromCSV() {
        if (csvFilePath.isEmpty()) {
            throw new IllegalArgumentException("csvFilePath cannot be empty");
        }
        consoleLogger.debugPrintln("\n[Starting to read from " + csvFilePath +"]");
        URL url = PortfolioTrackerApplication.class.getClassLoader().getResource(csvFilePath);
        List<PositionCSVRecord> records = parseCSV(Paths.get(url.getPath()));
        records.forEach(record -> consoleLogger.debugPrintln(record.toString()));
        return records;
    }

    public List<PositionCSVRecord> parseCSV(Path csvPath) {
        return CsvUtils.readCsv(csvPath, (fields) -> {
            String symbol = fields[0];
            BigDecimal quantity = new BigDecimal(fields[1]);
            return new PositionCSVRecord(symbol, quantity);
        });
    }


}
