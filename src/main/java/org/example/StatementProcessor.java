package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class StatementProcessor {

    public BigDecimal calculateBalance(List<Transaction> transactions) {
        return transactions.stream()
                .map(Transaction::signedAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_EVEN);
    }

    public Map<String, BigDecimal> balanceByAccount(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::accountId,
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Transaction::signedAmount,
                                BigDecimal::add
                        )
                ));
    }

    public List<Transaction> buildStatement(List<Transaction> transactions, String accountId) {
        return transactions.stream()
                .filter(tx -> tx.accountId().equals(accountId))
                .sorted(Comparator.comparing(Transaction::date).reversed()
                        .thenComparing(Transaction::amount, Comparator.reverseOrder()))
                .toList();
    }

    public Optional<Transaction> findLargestDebit(List<Transaction> transactions) {
        return transactions.stream()
                .filter(tx -> tx.type() == TransactionType.DEBIT)
                .max(Comparator.comparing(Transaction::amount));
    }
}
