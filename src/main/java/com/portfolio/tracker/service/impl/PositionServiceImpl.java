package com.portfolio.tracker.service.impl;

import com.portfolio.tracker.domain.bo.Position;
import com.portfolio.tracker.domain.dto.PositionCSVRecord;
import com.portfolio.tracker.service.CsvService;
import com.portfolio.tracker.service.PositionService;
import com.portfolio.tracker.service.SecurityService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PositionServiceImpl implements PositionService {

    private final SecurityService securityService;
    private final CsvService csvService;
    private List<Position> CACHED_POSITIONS = new ArrayList<>();

    public PositionServiceImpl(SecurityService securityService, CsvService csvService) {
        this.securityService = securityService;
        this.csvService = csvService;
    }

    @Override
    public void loadPositions() {
        CACHED_POSITIONS.clear();
        // 1- read from csv
        List<PositionCSVRecord> records = csvService.loadPositionsFromCSV();
        // 2- resolve security
        CACHED_POSITIONS = securityService.resolveSecuritiesCSVRecords(records);
    }

    @Override
    public List<Position> getPositions() {
        if (CACHED_POSITIONS.isEmpty()) {
            loadPositions();
        }
        return Collections.unmodifiableList(CACHED_POSITIONS);
    }
}
