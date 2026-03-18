package com.investcalc.view;

import com.investcalc.model.InvestmentInput;
import com.investcalc.model.InvestmentResult;
import com.investcalc.model.MonthlyEntry;
import com.investcalc.service.CalculatorService;
import com.investcalc.validator.InputValidator;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ConsoleView {

    private final Scanner           scanner   = new Scanner(System.in);
    private final CalculatorService service   = new CalculatorService();
    private final InputValidator    validator = new InputValidator();
    private final NumberFormat      currency  =
            NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public void run() {
        printHeader();

        boolean continuar = true;
        while (continuar) {
            try {
                InvestmentInput  input  = lerEntrada();
                InvestmentResult result = service.calculate(input);
                exibirResultado(result);
            } catch (IllegalArgumentException e) {
                System.out.println();
                System.out.println("  [ERRO] " + e.getMessage());
            }

            System.out.print("\n  Deseja calcular novamente? (s/n): ");
            continuar = scanner.nextLine().trim().equalsIgnoreCase("s");
        }

        System.out.println("\n  Encerrando. Ate logo!\n");
    }

    private InvestmentInput lerEntrada() {
        System.out.println();
        System.out.println("  ----------------------------------------");

        System.out.print("  Aporte inicial      (R$)...: ");
        BigDecimal aporte = parseBigDecimal(scanner.nextLine());
        validator.validateInitialAmount(aporte);

        System.out.print("  Aporte mensal       (R$)...: ");
        BigDecimal aporteMensal = parseBigDecimal(scanner.nextLine());
        validator.validateMonthlyContribution(aporteMensal);

        System.out.print("  Taxa de juros mensal (%)...: ");
        BigDecimal taxa = parseBigDecimal(scanner.nextLine());
        validator.validateMonthlyRate(taxa);

        System.out.print("  Periodo  (meses)...........: ");
        int meses = parseInteiro(scanner.nextLine());
        validator.validateMonths(meses);

        return new InvestmentInput(aporte, aporteMensal, taxa, meses);
    }

    private void exibirResultado(InvestmentResult r) {
        System.out.println();
        System.out.println("  ========================================");
        System.out.println("         RESUMO DO INVESTIMENTO           ");
        System.out.println("  ========================================");
        System.out.printf ("  Aporte inicial  : %s%n", currency.format(r.initialAmount()));
        System.out.printf ("  Aporte mensal   : %s%n", currency.format(r.monthlyContribution()));
        System.out.printf ("  Total investido : %s%n", currency.format(r.totalInvested()));
        System.out.printf ("  Total rendido   : %s%n", currency.format(r.totalEarnings()));
        System.out.printf ("  Montante final  : %s%n", currency.format(r.finalAmount()));
        System.out.println("  ----------------------------------------");
        System.out.println("  MES   RENDIMENTO MENSAL      SALDO ACUMULADO");
        System.out.println("  ----------------------------------------");

        List<MonthlyEntry> entries  = r.monthlyEntries();
        boolean            resumido = entries.size() > 24;

        for (MonthlyEntry e : entries) {
            if (resumido && e.month() > 12 && e.month() <= entries.size() - 12) {
                if (e.month() == 13) {
                    System.out.println("  ...   [meses intermediarios omitidos]");
                }
                continue;
            }
            System.out.printf("  %-5d %-24s %s%n",
                    e.month(),
                    currency.format(e.earnings()),
                    currency.format(e.balance()));
        }

        System.out.println("  ========================================");
        System.out.println();
    }

    private void printHeader() {
        System.out.println();
        System.out.println("  +======================================+");
        System.out.println("  |   CALCULADORA DE JUROS COMPOSTOS    |");
        System.out.println("  |        Java 17  |  BigDecimal        |");
        System.out.println("  +======================================+");
    }

    private BigDecimal parseBigDecimal(String raw) {
        try {
            return new BigDecimal(raw.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Valor invalido. Use apenas numeros. Ex: 1500.00");
        }
    }

    private int parseInteiro(String raw) {
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Valor invalido. Informe um numero inteiro. Ex: 24");
        }
    }
}