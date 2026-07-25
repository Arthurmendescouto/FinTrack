package com.example.fintrack.controller;

import com.example.fintrack.dto.FinancialSummaryDTO;
import com.example.fintrack.dto.TransactionRequestDTO;
import com.example.fintrack.dto.TransactionResponseDTO;
import com.example.fintrack.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService service;

    private final Long MOCK_USER_ID = 1L;

    @GetMapping("/summary")
    public ResponseEntity<FinancialSummaryDTO> getSummary() {
        return ResponseEntity.ok(service.getSummary(MOCK_USER_ID));
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> listAll() {
        return ResponseEntity.ok(service.listAll(MOCK_USER_ID));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id, MOCK_USER_ID));
    }

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> create(@RequestBody TransactionRequestDTO dto) {
        return ResponseEntity.ok(service.create(dto, MOCK_USER_ID));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> update(@PathVariable Long id, @RequestBody TransactionRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto, MOCK_USER_ID));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id, MOCK_USER_ID);
        return ResponseEntity.noContent().build();
    }
}