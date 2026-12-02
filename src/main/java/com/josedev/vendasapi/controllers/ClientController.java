package com.josedev.vendasapi.controllers;

import com.josedev.vendasapi.database.models.ClientEntity;
import com.josedev.vendasapi.services.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    @Operation(description = "List All Clients")
    public ResponseEntity<List<ClientEntity>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @GetMapping("/search")
    public ResponseEntity<List<ClientEntity>> findByName(@RequestParam(name = "name") String name) {
        return ResponseEntity.ok(clientService.findByName(name));
    }

    @GetMapping("/page")
    public ResponseEntity<Page<ClientEntity>> findByNamePage(@RequestParam(name = "name") String name, Pageable pageable) {
        return ResponseEntity.ok(clientService.findByPage(name, pageable));
    }

    @GetMapping("/{id}")
    @Operation(description = "Find a Client by ID")
    public ResponseEntity<ClientEntity> findById(@PathVariable Long id) {
        ClientEntity client = clientService.findById(id);
        return client != null ?
                ResponseEntity.ok().body(client) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(description = "Delete a Client by ID")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    @Operation(description = "Update a Client by ID")
    public ResponseEntity<ClientEntity> update(@PathVariable Long id, @RequestBody ClientEntity client) {
        ClientEntity clientUpdated = clientService.update(id, client);
        return clientUpdated != null ?
                ResponseEntity.ok().body(clientUpdated) : ResponseEntity.notFound().build();
    }

}
