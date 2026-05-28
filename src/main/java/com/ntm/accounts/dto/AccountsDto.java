package com.ntm.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Customer Accounts details"
)
public class AccountsDto {

    @Schema(description = "account Number" , example = "1234567890")
    @NotEmpty(message = "Account Number Should not be Empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Account number should be 10 digits")
    private Long accountNumber;

    @Schema(description = "account Type details" , example = "Savings")
    @NotEmpty(message = "Account Type Should not be Empty")
    private String accountType;

    @Schema(description = "branch Address" , example = "123 MainStreet")
    @NotEmpty(message = "Branch Address Should not be Empty")
    private String branchAddress;
}
