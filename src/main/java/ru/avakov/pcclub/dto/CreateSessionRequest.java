package ru.avakov.pcclub.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateSessionRequest(
        @NotNull (message = "id компьютера не может быть пустым")
        @Positive (message = "id компьютера не может быть меньшим или равным нулю") //
        Long computerId
) {
}
