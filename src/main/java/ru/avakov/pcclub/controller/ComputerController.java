package ru.avakov.pcclub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.avakov.pcclub.dto.ComputerResponse;
import ru.avakov.pcclub.service.ComputerService;

import java.util.List;

@RestController
@RequestMapping("/api/computers")
public class ComputerController {
    private final ComputerService computerService;

    @Autowired
    public ComputerController(ComputerService computerService) {
        this.computerService = computerService;
    }

    @GetMapping // возвращает все компьютеры
    public List<ComputerResponse> getAll() {
        return computerService.findAll();
    }

    @GetMapping("/{id}") // возвращает компьютер по id
    public ComputerResponse getById(@PathVariable Long id) {
        return computerService.getById(id);
    }
}
