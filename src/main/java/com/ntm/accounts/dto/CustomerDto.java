package com.ntm.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold Customer and Accounts details"
)
public class CustomerDto {

    @Schema(description = "Customer name" , example = "sudha")
    @NotEmpty(message = "Customer Name Should not be empty")
    @Size(min = 5 , max = 20 , message = "size should be between 5-20 characters")
    private String name;

    @Schema(description = "Customer email" , example = "s@example.com")
    @NotEmpty(message = "Email should not be empty")
    @Email(message = "please provide valid email address")
    private String email;

    @Schema(description = "Customer MobileNumber" , example = "1230945789")
    @NotEmpty(message = "Mobile number should not be empty")
    @Pattern(regexp = "(^$|[0-9]{10})" , message = "Mobile number must be 10 digits ")
    private String mobileNumber;

    @Schema(description = "Customer Account Details" )
    private AccountsDto accountsDto;
}
