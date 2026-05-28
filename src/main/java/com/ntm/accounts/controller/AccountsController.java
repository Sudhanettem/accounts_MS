package com.ntm.accounts.controller;

import com.ntm.accounts.constants.AccountsConstants;
import com.ntm.accounts.dto.CustomerDto;
import com.ntm.accounts.dto.ErrorResponseDto;
import com.ntm.accounts.dto.ResponseDto;
import com.ntm.accounts.service.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Account Service Rest API for CRUD operations",
        description = "to CREATE,FETCH,UPDATE,DELETE Account and Customer details"

)
@RestController
@AllArgsConstructor
@RequestMapping(path = "/api" , produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class AccountsController {

    private IAccountService iAccountService;

    @Operation(
            summary = "Create Rest API",
            description = "Account Rest Service Create Operation"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Httpstatus_CREATED"
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCustomer(@Valid @RequestBody CustomerDto customerDto){
        iAccountService.createAccount(customerDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.httpStatusCode201,
                                        AccountsConstants.httpStatus201Msg));
    }
    @Operation(
            summary = "Fetch Rest API",
            description = "Account Rest Service Fetch Operation"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Httpstatus_OK"
    )
    @GetMapping("/read")
    public ResponseEntity<CustomerDto> fetchAccountDetails(@Pattern(regexp = "(^$|[0-9]{10})" , message = "Mobile number must be 10 digits ")
                                                               @RequestParam String mobileNumber){
        CustomerDto customerDto = iAccountService.fetchAccount(mobileNumber);

        return ResponseEntity.status(HttpStatus.OK).body(customerDto);

    }
    @Operation(
            summary = "Update Rest API",
            description = "Account Rest Service Update Operation"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Httpstatus_OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Httpstatus 417 Error message",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Httpstatus Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateCustomerDetails(@Valid @RequestBody CustomerDto customerDto){
        boolean updated = iAccountService.updateAccount(customerDto);
        if(updated) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.httptStatus200, AccountsConstants.httpStatus200Msg));
        }
        else{
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountsConstants.httpStatus417 , AccountsConstants.httpStatus417UpdateMsg));
        }
    }
    @Operation(
            summary = "Delete Rest API",
            description = "Account Rest Service Delete Operation"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Httpstatus_OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Httpstatus 417 Error message",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Httpstatus Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @DeleteMapping("delete")
    public ResponseEntity<ResponseDto> deleteAccount(@RequestParam @Pattern(regexp = "(^$|[0-9]{10})" , message = "Mobile number must be 10 digits ")
                                                         String mobileNumber){
        boolean deleted = iAccountService.deleteAccount(mobileNumber);
        if(deleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.httptStatus200 , AccountsConstants.httpStatus200Msg));
        }
        else{
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountsConstants.httpStatus417,AccountsConstants.httpStatus417DeleteMsg));
        }
    }
}
