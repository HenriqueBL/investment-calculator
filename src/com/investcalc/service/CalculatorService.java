package com.investcalc.service;

import com.investcalc.model.InvestmentInput;
import com.investcalc.model.InvestmentResult;
import com.investcalc.model.MonthlyEntry;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CalculatorService {

    private static final MathContext MC    = new MathContext(15, RoundingMode.HALF_UP);
    private static final int         SCALE = 2;

    public InvestmentResult calculate(InvestmentInput input) {

        BigDecimal rate         = input.monthlyRate().divide(new BigDecimal("100"), MC);
        BigDecimal balance      = input.initialAmount();
        BigDecimal totalInvested = input.initialAmount();
        List<MonthlyEntry> entries = new ArrayList<>();

        for (int month = 1; month <= input.months(); month++) {

            // Aplica juros sobre o saldo atual
            BigDecimal earnings = balance.multiply(rate, MC)
                    .setScale(SCALE, RoundingMode.HALF_UP);

            // Credita juros + aporte mensal ao saldo
            balance = balance.add(earnings).add(input.monthlyContribution())
                    .setScale(SCALE, RoundingMode.HALF_UP);

            // Acumula total investido (aportes mensais)
            totalInvested = totalInvested.add(input.monthlyContribution())
                    .setScale(SCALE, RoundingMode.HALF_UP);

            entries.add(new MonthlyEntry(month, earnings, balance));
        }

        BigDecimal totalEarnings = balance.subtract(totalInvested)
                .setScale(SCALE, RoundingMode.HALF_UP);

        return new InvestmentResult(
                input.initialAmount(),
                input.monthlyContribution(),
                totalInvested,
                balance,
                totalEarnings,
                entries
        );
    }
}