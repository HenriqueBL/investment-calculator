package com.investcalc.model;

import java.math.BigDecimal;
import java.util.List;

public record InvestmentResult(
        BigDecimal initialAmount,
        BigDecimal monthlyContribution,
        BigDecimal totalInvested,
        BigDecimal finalAmount,
        BigDecimal totalEarnings,
        List<MonthlyEntry> monthlyEntries
) {}