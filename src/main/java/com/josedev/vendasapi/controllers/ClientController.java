package com.josedev.vendasapi.controllers;

import com.josedev.vendasapi.database.models.ClientEntity;
import com.josedev.vendasapi.services.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/clients")
@RequiredArgsConstructor
@Tag(name = "ClientController")
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(description = "Create a new Client")
    public ResponseEntity<ClientEntity> save(@RequestBody ClientEntity client) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                clientService.save(client)
        );
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    @Operation(description = "List All Clients")
    public ResponseEntity<List<ClientEntity>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }
}
