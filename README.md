# Investment Calculator

A console-based compound interest calculator built with Java 17, designed with clean architecture and financial precision in mind.

## Features

- Compound interest calculation with monthly contributions
- Month-by-month earnings breakdown
- Input validation with descriptive error messages
- Monetary precision using `BigDecimal` (no floating-point rounding errors)
- Layered architecture separating model, service, validator and view

## Tech Stack

- Java 17
- No external dependencies

## Project Structure
```
src/
└── com/investcalc/
    ├── Main.java
    ├── model/
    │   ├── InvestmentInput.java
    │   ├── InvestmentResult.java
    │   └── MonthlyEntry.java
    ├── service/
    │   └── CalculatorService.java
    ├── validator/
    │   └── InputValidator.java
    └── view/
        └── ConsoleView.java
```

## Getting Started

### Prerequisites

- JDK 17 or higher — [Download here](https://adoptium.net)

### Running with IntelliJ IDEA

1. Open the project: `File > Open` → select the `InvestmentCalculator` folder
2. Set the SDK: `File > Project Structure > SDK` → Java 17
3. Mark the sources root: right-click on `src` → `Mark Directory as > Sources Root`
4. Run `Main.java`

### Running from the terminal
```bash
# Compile
javac -d out -sourcepath src src/com/investcalc/Main.java

# Run
java -cp out com.investcalc.Main
```

## Usage Example
```
  +======================================+
  |   CALCULADORA DE JUROS COMPOSTOS    |
  |        Java 17  |  BigDecimal        |
  +======================================+

  ----------------------------------------
  Aporte inicial      (R$)...: 10000
  Aporte mensal       (R$)...: 500
  Taxa de juros mensal (%)...: 1
  Periodo  (meses)...........: 12

  ========================================
         RESUMO DO INVESTIMENTO
  ========================================
  Aporte inicial  : R$ 10.000,00
  Aporte mensal   : R$ 500,00
  Total investido : R$ 16.000,00
  Total rendido   : R$ 1.072,97
  Montante final  : R$ 17.072,97
  ----------------------------------------
  MES   RENDIMENTO MENSAL      SALDO ACUMULADO
  ----------------------------------------
  1     R$ 100,00               R$ 10.600,00
  2     R$ 106,00               R$ 11.206,00
  ...
  12    R$ 162,60               R$ 17.072,97
  ========================================
```

## Key Design Decisions

**`BigDecimal` over `double`** — floating-point types like `double` cannot represent most decimal fractions exactly, leading to rounding errors that are unacceptable in financial calculations. `BigDecimal` provides arbitrary-precision arithmetic with explicit rounding control (`HALF_UP`, the standard banking rounding mode).

**Java Records** — introduced in Java 16, records are immutable data carriers with auto-generated constructors, getters, `equals`, `hashCode` and `toString`. They are ideal for value objects like `InvestmentInput` and `MonthlyEntry`.

**Layered architecture** — the project separates concerns into four layers: `model` (data), `validator` (input rules), `service` (business logic) and `view` (console I/O). Swapping the console interface for a GUI or REST API requires no changes to the core logic.

## License

This project is licensed under the MIT License.
