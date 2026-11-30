package ru.avakov.pcclub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ComputerIsOccupiedNowException extends RuntimeException {
    public ComputerIsOccupiedNowException(Long id) {
        super("Удалить компьютер с id= "+id+" нельзя. Его статус - занят клиентом");
    }
}
