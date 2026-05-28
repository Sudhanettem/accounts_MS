package com.ntm.accounts.mappers;

import com.ntm.accounts.dto.CustomerDto;
import com.ntm.accounts.entity.Customers;

public class CustomerMapper {

    public static Customers convertDtoToEntity(CustomerDto dto , Customers customer){
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setMobileNumber(dto.getMobileNumber());

        return customer;
    }

    public static CustomerDto convertEntityToDto(Customers customer , CustomerDto dto){
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setMobileNumber(customer.getMobileNumber());

        return dto;
    }
}
