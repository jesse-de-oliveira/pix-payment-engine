package org.example;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Transaction(String id, String accountId, BigDecimal amount, TransactionType type, LocalDate date) {

    public Transaction {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(accountId, "accountId");
        Objects.requireNonNull(amount, "amount");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(date, "date");

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
    }

    public BigDecimal signedAmount() {
        return switch (type) {
            case CREDIT -> amount;
            case DEBIT -> amount.negate();
        };
    }



}
