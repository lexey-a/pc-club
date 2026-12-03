package ru.avakov.pcclub.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.avakov.pcclub.dto.SessionResponse;
import ru.avakov.pcclub.entity.Computer;
import ru.avakov.pcclub.entity.ComputerStatus;
import ru.avakov.pcclub.entity.Session;
import ru.avakov.pcclub.exception.ComputerIsOccupiedNowException;
import ru.avakov.pcclub.exception.ComputerNotFoundException;
import ru.avakov.pcclub.exception.ComputerOnMaintenanceException;
import ru.avakov.pcclub.mapper.SessionMapper;
import ru.avakov.pcclub.repository.ComputerRepository;
import ru.avakov.pcclub.repository.SessionRepository;

import java.util.Optional;

@Service
public class SessionService {
    private static final Logger log = LoggerFactory.getLogger(SessionService.class);
    private final SessionRepository sessionRepository;
    private final ComputerRepository computerRepository;
    private final SessionMapper sessionMapper;

    public SessionService(SessionRepository sessionRepository, ComputerRepository computerRepository, SessionMapper sessionMapper) {
        this.sessionRepository = sessionRepository;
        this.computerRepository = computerRepository;
        this.sessionMapper = sessionMapper;
    }

    @Transactional
    public SessionResponse create (Long computerId) {

        Optional<Computer> computerOptional = computerRepository.findById(computerId);

        if (computerOptional.isEmpty()) {
            throw new ComputerNotFoundException(computerId); // 404
        }

        Computer computer = computerOptional.get();

        if (computer.getStatus() == ComputerStatus.OCCUPIED) {
            throw new ComputerIsOccupiedNowException(computerId, computer.getNumber()); // 409
        }

        if (computer.getStatus() == ComputerStatus.MAINTENANCE) {
            throw new ComputerOnMaintenanceException(computer.getNumber()); // 409
        }

        Session session = new Session(computer);
        computer.setStatus(ComputerStatus.OCCUPIED);

        return sessionMapper.toResponse(sessionRepository.save(session));
    }
}
