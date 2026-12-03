package ru.avakov.pcclub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.avakov.pcclub.entity.Session;

public interface SessionRepository extends JpaRepository<Session, Long> {
}
