package ru.avakov.pcclub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.avakov.pcclub.entity.Computer;

@Repository
public interface ComputerRepository extends JpaRepository<Computer, Long> { // <Сущность, первичный ключ>
    boolean existsByNumber(String number);
}