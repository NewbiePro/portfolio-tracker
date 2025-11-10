package com.portfolio.tracker.service;

import com.portfolio.tracker.domain.bo.Position;
import com.portfolio.tracker.domain.dto.PositionCSVRecord;

import java.util.List;

public interface SecurityService {

    List<Position> resolveSecuritiesCSVRecords(List<PositionCSVRecord> positionCSVRecords);
}
