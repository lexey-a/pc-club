package ru.avakov.pcclub.mapper;

import org.springframework.stereotype.Component;
import ru.avakov.pcclub.dto.SessionResponse;
import ru.avakov.pcclub.entity.Session;

@Component
public class SessionMapper {
    public SessionResponse toResponse (Session session){
        return new SessionResponse(
                session.getId(),
                session.getComputer().getId(),
                session.getComputer().getNumber(),
                session.getStartedAt(),
                session.getFinishedAt(),
                session.getSessionStatus(),
                session.getPricePerHour(),
                session.getTotalCost()
        );
    }
}
