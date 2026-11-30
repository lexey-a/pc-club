package ru.avakov.pcclub.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.avakov.pcclub.dto.ComputerResponse;
import ru.avakov.pcclub.entity.Computer;
import ru.avakov.pcclub.entity.ComputerStatus;
import ru.avakov.pcclub.entity.Zone;
import ru.avakov.pcclub.exception.ComputerIsOccupiedNowException;
import ru.avakov.pcclub.exception.ComputerNotFoundException;
import ru.avakov.pcclub.exception.ComputerNumberAlreadyExistException;
import ru.avakov.pcclub.mapper.ComputerMapper;
import ru.avakov.pcclub.repository.ComputerRepository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class ComputerService {
    private final ComputerRepository computerRepository;
    private final ComputerMapper computerMapper;

    public ComputerService(ComputerRepository computerRepository, ComputerMapper computerMapper) {
        this.computerRepository = computerRepository;
        this.computerMapper = computerMapper;
    }


    @Transactional(readOnly = true)
    public List<ComputerResponse> findAll() {
        return computerRepository.findAll() // List всех сущностей Computer из таблицы computers
                .stream() // конвейер сущностей Computer
                .map(computerMapper::toResponse) // преобразуем сущности по методу toResponse (преобразуем в ДТО через маппер)
                .toList(); // преобразуем поток обратно в List
    }

    @Transactional(readOnly = true)
    public ComputerResponse getById(Long id) {
        Optional<Computer> computer = computerRepository.findById(id); // компьютер с конкретным id (в optional обертке)

        if (computer.isEmpty()) { // проверка, есть ли в обертке компьютер
            throw new ComputerNotFoundException(id);
        }

        return computerMapper.toResponse(computer.get()); // если не вылетело исключение, вынимаем компьютер из обертки и преобразуем в дто через маппер
    }

    @Transactional
    public ComputerResponse create(String number, Zone zone, BigDecimal hourlyPrice){

        if (computerRepository.existsByNumber(number)) {
            throw new ComputerNumberAlreadyExistException(number);
        }

        return computerMapper.toResponse(computerRepository.save(new Computer(number, zone, hourlyPrice)));
    }

    @Transactional
    public ComputerResponse update(Long id, String number, Zone zone, BigDecimal hourlyPrice){
        Optional<Computer> computerOptional = computerRepository.findById(id);

        if (computerOptional.isEmpty()) {
            throw new ComputerNotFoundException(id);
        }

        Computer computer=computerOptional.get();

        if (number != null){

            if (!computer.getNumber().equals(number) && computerRepository.existsByNumber(number)){
                throw new ComputerNumberAlreadyExistException(number);
            }

            computer.setNumber(number);
        }

        if (zone != null){
            computer.setZone(zone);
        }

        if (hourlyPrice != null){
            computer.setHourlyPrice(hourlyPrice);
        }

        return computerMapper.toResponse(computer);
    }

    @Transactional
    public void delete(Long id){
        Optional<Computer> computerOptional = computerRepository.findById(id);

        if (computerOptional.isEmpty()) {
            throw new ComputerNotFoundException(id);
        }

        Computer computer = computerOptional.get();

        if (computer.getStatus() == ComputerStatus.OCCUPIED) {
            throw new ComputerIsOccupiedNowException(id);
        }

        computerRepository.delete(computer);
    }
}
