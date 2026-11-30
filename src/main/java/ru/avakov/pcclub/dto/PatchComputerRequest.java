package ru.avakov.pcclub.dto;

import jakarta.validation.constraints.*;
import ru.avakov.pcclub.entity.Zone;

import java.math.BigDecimal;

public record PatchComputerRequest(
        @Size(max = 20, message = "Номер не может быть длиннее 20 симв.")
        String number,

        Zone zone,

        @DecimalMin(value = "0.01", message = "цена не может быть меньше 0.01 руб" )
        @Digits(integer = 8, fraction = 2, message = "допустимый формат: 12345678.90 (максимум 8 знаком перед точкой и 2 после)")
        BigDecimal hourlyPrice
){
}
