package com.rikkeipay.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record TransferRequest(
    @NotBlank(message = "Sender account ID must not be blank")
    String senderAccountId,

    @NotBlank(message = "Receiver account number must not be blank")
    @Size(min = 5, max = 20, message = "Receiver account number must be between 5 and 20 characters")
    String receiverAccountNumber,

    @NotBlank(message = "Bank code must not be blank")
    @Pattern(regexp = "^(VCB|TCB|MB|BIDV|CTG|ACB)$", message = "Bank code must be in the valid list (e.g., VCB, TCB, MB, etc.)")
    String bankCode,

    @NotNull(message = "Amount must not be null")
    @DecimalMin(value = "10000.0", inclusive = false, message = "Amount must be strictly greater than 10,000 VND")
    BigDecimal amount,

    String description
) {}
