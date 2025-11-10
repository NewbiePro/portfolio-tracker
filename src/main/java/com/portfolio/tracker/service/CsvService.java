package com.portfolio.tracker.service;

import com.portfolio.tracker.domain.dto.PositionCSVRecord;

import java.util.List;

public interface CsvService {
    List<PositionCSVRecord> loadPositionsFromCSV();
}
