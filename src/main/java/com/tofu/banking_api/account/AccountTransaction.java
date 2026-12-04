package com.tofu.banking_api.account;

// the Java version of the table created earlier

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "account_transaction")
public class AccountTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false, updatable = false)
    private Account account;

    @Enumerated (EnumType.STRING)
    @Column (nullable = false, updatable = false, length = 20)
    private TransactionType type;

    @Column (nullable = false, updatable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column (name = "balance_after", nullable = false, updatable = false, precision = 19, scale = 2)
    private BigDecimal balanceAfter;

    @Column (name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected AccountTransaction() {
        // required by JPA
    }

    public AccountTransaction (Account account, TransactionType type, BigDecimal amount, BigDecimal balanceAfter) {
        this.account = account;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public Account getAccount() { return account; }
    public TransactionType getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public Instant getCreatedAt() { return createdAt; }
    
}
