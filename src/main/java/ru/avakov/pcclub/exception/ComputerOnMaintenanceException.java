package ru.avakov.pcclub.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class ComputerOnMaintenanceException extends RuntimeException {
    public ComputerOnMaintenanceException(String number) {
        super("Компьютер с номером = "+number+" на обслуживании");
    }
}
