package ru.avakov.pcclub.dto;

import ru.avakov.pcclub.entity.ComputerStatus;
import ru.avakov.pcclub.entity.Zone;

import java.math.BigDecimal;
import java.time.Instant;

public record ComputerResponse(
        Long id,
        String number,
        Zone zone,
        ComputerStatus status,
        BigDecimal hourlyPrice,
        Instant createdAt
) {
}
