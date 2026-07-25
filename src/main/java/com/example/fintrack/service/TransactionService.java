package com.example.fintrack.service;

import com.example.fintrack.dto.FinancialSummaryDTO;
import com.example.fintrack.dto.TransactionRequestDTO;
import com.example.fintrack.dto.TransactionResponseDTO;
import com.example.fintrack.entity.Transaction;
import com.example.fintrack.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repository;

    public FinancialSummaryDTO getSummary(Long userId) {
        BigDecimal totalIncomes = repository.sumIncomesByUserId(userId);
        BigDecimal totalExpenses = repository.sumExpensesByUserId(userId);
        BigDecimal netBalance = totalIncomes.subtract(totalExpenses);

        return new FinancialSummaryDTO(totalIncomes, totalExpenses, netBalance);
    }

    public List<TransactionResponseDTO> listAll(Long userId) {
        return repository.findByUserIdOrderByDateDesc(userId)
                .stream()
                .map(t -> new TransactionResponseDTO(
                        t.getId(),
                        t.getDescription(),
                        t.getAmount(),
                        t.getDate(),
                        t.getType(),
                        t.getCategoryId()
                ))
                .toList();
    }

    public TransactionResponseDTO findById(Long id, Long userId) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!transaction.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized action");
        }

        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getDate(),
                transaction.getType(),
                transaction.getCategoryId()
        );
    }

    public TransactionResponseDTO create(TransactionRequestDTO dto, Long userId) {
        Transaction transaction = Transaction.builder()
                .description(dto.description())
                .amount(dto.amount())
                .date(dto.date())
                .type(dto.type())
                .categoryId(dto.categoryId())
                .userId(userId)
                .build();

        Transaction saved = repository.save(transaction);

        return new TransactionResponseDTO(
                saved.getId(),
                saved.getDescription(),
                saved.getAmount(),
                saved.getDate(),
                saved.getType(),
                saved.getCategoryId()
        );
    }

    public TransactionResponseDTO update(Long id, TransactionRequestDTO dto, Long userId) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!transaction.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized action");
        }

        transaction.setDescription(dto.description());
        transaction.setAmount(dto.amount());
        transaction.setDate(dto.date());
        transaction.setType(dto.type());
        transaction.setCategoryId(dto.categoryId());

        Transaction updated = repository.save(transaction);

        return new TransactionResponseDTO(
                updated.getId(),
                updated.getDescription(),
                updated.getAmount(),
                updated.getDate(),
                updated.getType(),
                updated.getCategoryId()
        );
    }

    public void delete(Long id, Long userId) {
        Transaction transaction = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!transaction.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized action");
        }

        repository.deleteById(id);
    }
}