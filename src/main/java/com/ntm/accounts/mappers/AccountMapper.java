package com.ntm.accounts.mappers;

import com.ntm.accounts.dto.AccountsDto;
import com.ntm.accounts.dto.CustomerDto;
import com.ntm.accounts.entity.Accounts;
import com.ntm.accounts.entity.Customers;


public class AccountMapper {

    public static Accounts convertDtoToEntity(AccountsDto dto , Accounts account){
        account.setAccountType(dto.getAccountType());
        account.setAccountNumber(dto.getAccountNumber());
        account.setBranchAddress(dto.getBranchAddress());

        return account;
    }

    public static AccountsDto convertEntityToDto(Accounts account , AccountsDto dto){
        dto.setAccountNumber(account.getAccountNumber());
        dto.setBranchAddress(account.getBranchAddress());
        dto.setAccountType(account.getAccountType());

        return dto;
    }
}
