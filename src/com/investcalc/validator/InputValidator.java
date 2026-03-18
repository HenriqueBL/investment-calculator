package com.investcalc.validator;

import java.math.BigDecimal;

public class InputValidator {

    public void validateInitialAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Aporte inicial deve ser maior que zero.");
        }
    }

    public void validateMonthlyContribution(BigDecimal contribution) {
        if (contribution == null || contribution.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Aporte mensal nao pode ser negativo. Use 0 para nenhum aporte.");
        }
    }

    public void validateMonthlyRate(BigDecimal rate) {
        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Taxa de juros deve ser maior que zero.");
        }
        if (rate.compareTo(new BigDecimal("100")) >= 0) {
            throw new IllegalArgumentException(
                    "Taxa de juros deve ser menor que 100%.");
        }
    }

    public void validateMonths(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException(
                    "Periodo deve ser maior que zero.");
        }
        if (months > 600) {
            throw new IllegalArgumentException(
                    "Periodo maximo permitido e 600 meses (50 anos).");
        }
    }
}