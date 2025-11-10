package com.portfolio.tracker.service;

import com.portfolio.tracker.domain.bo.Position;

import java.util.List;

public interface PositionService {

    void loadPositions();

    List<Position> getPositions();
}
