package org.oriontekclientes.controller;

import jakarta.validation.Valid;
import org.oriontekclientes.common.api.ApiResponse;
import org.oriontekclientes.dto.ClientRequestDTO;
import org.oriontekclientes.dto.ClientResponseDTO;
import org.oriontekclientes.service.IClientService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    public ClientController(IClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClientResponseDTO>>> getAll(@PageableDefault(size = 20, sort = "name") Pageable pageable) {
        List<ClientResponseDTO> clients = clientService.findAll(pageable);

        return ResponseEntity.ok(success(null, clients));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientResponseDTO>> getById(@PathVariable UUID id) {
        ClientResponseDTO client = clientService.findById(id);

        return ResponseEntity.ok(success(null, client));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClientResponseDTO>> create(@Valid @RequestBody ClientRequestDTO request) {
        ClientResponseDTO saved = clientService.createClient(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(success("Client created", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ClientResponseDTO>> update(@PathVariable UUID id, @Valid @RequestBody ClientRequestDTO request) {
        ClientResponseDTO client = clientService.updateClient(id, request);

        return ResponseEntity.ok(success("Client updated", client));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        clientService.deleteClient(id);

        return ResponseEntity.noContent().build();
    }

    private static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data, Instant.now());
    }
}
