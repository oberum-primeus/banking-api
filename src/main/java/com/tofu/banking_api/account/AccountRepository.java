package com.tofu.banking_api.account;

import org.hibernate.query.criteria.JpaCriteriaDelete;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByAccountNumber (String accountNumber);
}
