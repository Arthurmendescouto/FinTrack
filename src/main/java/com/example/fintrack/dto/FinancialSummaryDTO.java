package com.example.fintrack.dto;

import java.math.BigDecimal;

public record FinancialSummaryDTO(
        BigDecimal totalIncomes,
        BigDecimal totalExpenses,
        BigDecimal netBalance
) {}