package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] Args) {

        List<Transaction> transactions = List.of(
                new Transaction("TX-01","ACC-1", new BigDecimal("1000.00"), TransactionType.CREDIT, LocalDate.of(2026, 12, 1)),
                new Transaction("TX-02", "ACC-1", new BigDecimal("250.50"), TransactionType.DEBIT, LocalDate.of(2026, 12, 5)),
                new Transaction("TX-03", "ACC-1", new BigDecimal("400.00"), TransactionType.DEBIT, LocalDate.of(2026, 12, 5)),
                new Transaction("TX-04", "ACC-2", new BigDecimal("500.00"), TransactionType.CREDIT, LocalDate.of(2026, 12, 2)),
                new Transaction("TX-05", "ACC-2", new BigDecimal("120.25"), TransactionType.DEBIT, LocalDate.of(2026, 12, 10)),
                new Transaction("TX-06", "ACC-1", new BigDecimal("300.00"), TransactionType.CREDIT, LocalDate.of(2026, 12, 12))
        );

        StatementProcessor processor = new StatementProcessor();

        System.out.println("Total Balance: " + processor.calculateBalance(transactions));
        System.out.println("Balance By Account: " + processor.balanceByAccount(transactions));

        System.out.println("\nStatement for ACC-1:");
        processor.buildStatement(transactions, "ACC-1").forEach(System.out::println);

        System.out.println("\nLargest Debit: " + processor.findLargestDebit(transactions).orElse(null));

    }
}
