package ru.avakov.pcclub.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.avakov.pcclub.dto.ComputerResponse;
import ru.avakov.pcclub.entity.Computer;
import ru.avakov.pcclub.exception.ComputerNotFoundException;
import ru.avakov.pcclub.mapper.ComputerMapper;
import ru.avakov.pcclub.repository.ComputerRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class ComputerService {
    private final ComputerRepository computerRepository;
    private final ComputerMapper computerMapper;

    @Autowired
    public ComputerService(ComputerRepository computerRepository, ComputerMapper computerMapper) {
        this.computerRepository = computerRepository;
        this.computerMapper = computerMapper;
    }

    public List<ComputerResponse> findAll() {
        return computerRepository.findAll() // List всех сущностей Computer из таблицы computers
                .stream() // конвейер сущностей Computer
                .map(computerMapper::toResponse) // преобразуем сущности по методу toResponse (преобразуем в ДТО через маппер)
                .toList(); // преобразуем поток обратно в List
    }

    public ComputerResponse getById(Long id) {
        Optional<Computer> computer = computerRepository.findById(id); // компьютер с конкретным id (в optional обертке)
        if (computer.isEmpty()) // проверка, есть ли в обертке компьютер
            throw new ComputerNotFoundException(id);
        return computerMapper.toResponse(computer.get()); // если не вылетело исключение, вынимаем компьютер из обертки и преобразуем в дто через маппер
    }
}
