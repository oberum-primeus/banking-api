package com.tofu.banking_api.account;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    AccountRepository repository;

    @InjectMocks
    AccountService service;

    @Test
    void createsAccountWithDefaultCurrency() {
        when(repository.existsByAccountNumber(anyString())).thenReturn(false);
        when(repository.save(any(Account.class))).thenAnswer(inv -> inv.getArgument(0));

        AccountResponse response = service.create(
                new CreateAccountRequest("Juan Dela Cruz", new BigDecimal("1000.00"), null));

        assertThat(response.currency()).isEqualTo("PHP");
        assertThat(response.balance()).isEqualByComparingTo("1000.00");
        assertThat(response.accountNumber()).startsWith("ACC");
        assertThat(response.status()).isEqualTo(AccountStatus.ACTIVE);
    }

    @Test
    void throwsWhenAccountDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.get(99L))
                .isInstanceOf(AccountNotFoundException.class)
                .hasMessageContaining("99");
    }
}
