package ru.avakov.pcclub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ComputerIsOccupiedNowException extends RuntimeException {
    public ComputerIsOccupiedNowException(Long id, String number) {
        super("Компьютер с id= "+id+" и number = "+number+" занят клиентом");
    }
}
