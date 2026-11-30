package ru.avakov.pcclub.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.avakov.pcclub.dto.ComputerResponse;
import ru.avakov.pcclub.dto.CreateComputerRequest;
import ru.avakov.pcclub.dto.PatchComputerRequest;
import ru.avakov.pcclub.dto.PutComputerRequest;
import ru.avakov.pcclub.service.ComputerService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/computers")
public class ComputerController {
    private final ComputerService computerService;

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

    @PostMapping
    public ResponseEntity<ComputerResponse> create (@RequestBody @Valid CreateComputerRequest request){
        ComputerResponse created = computerService.create(
                request.number(),
                request.zone(),
                request.hourlyPrice()
        );

        URI location = URI.create("/api/computers/" + created.id());

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ComputerResponse put (@PathVariable Long id, @RequestBody @Valid PutComputerRequest request){
        return computerService.update(id, request.number(), request.zone(), request.hourlyPrice());
    }

    @PatchMapping("/{id}")
    public ComputerResponse patch (@PathVariable Long id, @RequestBody @Valid PatchComputerRequest request){
        return computerService.update(id, request.number(), request.zone(), request.hourlyPrice());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        computerService.delete(id);
    }
}
