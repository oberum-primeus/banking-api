package com.tofu.banking_api.account;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
public class AccountService {

    private static final String DEFAULT_CURRENCY = "PHP";
    private static final SecureRandom RANDOM = new SecureRandom();

    private final AccountRepository repository;

    public AccountService (AccountRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AccountResponse create (CreateAccountRequest request) {
        String currency = request.currency() != null ? request.currency() : DEFAULT_CURRENCY;
        Account account = new Account(
                generateUniqueAccountNumber(),
                request.ownerName().trim(),
                request.initialDeposit(),
                currency
        );
        return AccountResponse.from(repository.save(account));
    }

    // finds the account using the associated account number
    @Transactional (readOnly = true)
    public AccountResponse get(long id) {
        return repository.findById(id)
                .map(AccountResponse::from)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

    // ???
    @Transactional (readOnly = true)
    public Page<AccountResponse> list (Pageable pageable) {
        return repository.findAll(pageable).map(AccountResponse::from);
    }

    //
    private String generateUniqueAccountNumber() {
        String number;
        do {
            number = "ACC" + String.format("%010d", RANDOM.nextLong(10_000_000_000L));
        } while (repository.existsByAccountNumber(number));
        return number;
    }

}
