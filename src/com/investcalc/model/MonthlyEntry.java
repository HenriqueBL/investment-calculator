package com.investcalc.model;

import java.math.BigDecimal;

public record MonthlyEntry(
        int month,
        BigDecimal earnings,
        BigDecimal balance
) {}