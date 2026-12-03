package ru.avakov.pcclub.dto;

import ru.avakov.pcclub.entity.SessionStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record SessionResponse(
        Long id,
        Long computerId,
        String computerNumber,
        Instant startedAt,
        Instant finishedAt,
        SessionStatus sessionStatus,
        BigDecimal pricePerHour,
        BigDecimal totalCost
) {
}
