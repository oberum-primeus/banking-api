package com.tofu.banking_api.account;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotBlank(message = "ownerName is required")
        @Size(max = 100, message = "ownerName must not exceed 100 characters")
        String ownerName,

        @NotNull(message = "Initial deposit is required")
        @PositiveOrZero(message = "initialDeposit cannot be negative")
        @Digits(integer = 17, fraction = 2, message = "initialDeposit allows at most 2 decimal places.")
        BigDecimal initialDeposit,

        @Pattern(regexp = "[A-Z]{3}", message = "currency must be a 3-letter uppercase code, e.g. PHP")
        String currency

) {
}
