package ru.avakov.pcclub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ComputerNumberAlreadyExistException extends RuntimeException {
    public ComputerNumberAlreadyExistException(String number) {
        super("Компьютер с номером = "+number+" уже существует");
    }
}
