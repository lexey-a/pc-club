package ru.avakov.pcclub.mapper;

import org.springframework.stereotype.Component;
import ru.avakov.pcclub.dto.ComputerResponse;
import ru.avakov.pcclub.entity.Computer;

@Component
public class ComputerMapper {
    public ComputerResponse toResponse(Computer computer) {
        return new ComputerResponse(
                computer.getId(),
                computer.getNumber(),
                computer.getZone(),
                computer.getStatus(),
                computer.getHourlyPrice(),
                computer.getCreatedAt()
        );
    }
}
