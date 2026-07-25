package com.example.fintrack.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequestDTO(
        String description,
        BigDecimal amount,
        LocalDate date,
        String type,
        Long categoryId
) {}