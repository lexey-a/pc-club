package ru.avakov.pcclub.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.avakov.pcclub.dto.CreateSessionRequest;
import ru.avakov.pcclub.dto.SessionResponse;
import ru.avakov.pcclub.service.SessionService;

import java.net.URI;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {
    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping
    public ResponseEntity<SessionResponse> create(@RequestBody @Valid CreateSessionRequest request){
        SessionResponse created = sessionService.create(request.computerId());

        URI location = URI.create("/api/sessions"+created.computerId());

        return ResponseEntity.created(location).body(created);
    }
}
