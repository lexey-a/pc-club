package ru.avakov.pcclub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ComputerNotFoundException extends RuntimeException {
    public ComputerNotFoundException(Long id) {
        super("Компьютер с id = " + id + " не найден");
    }
}
