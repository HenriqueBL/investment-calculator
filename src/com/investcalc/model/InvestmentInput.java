package com.investcalc.model;

import java.math.BigDecimal;

public record InvestmentInput(
        BigDecimal initialAmount,
        BigDecimal monthlyContribution,
        BigDecimal monthlyRate,
        int months
) {}