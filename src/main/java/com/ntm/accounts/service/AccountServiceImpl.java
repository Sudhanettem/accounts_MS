package com.ntm.accounts.service;

import com.ntm.accounts.constants.AccountsConstants;
import com.ntm.accounts.dto.AccountsDto;
import com.ntm.accounts.dto.CustomerDto;
import com.ntm.accounts.entity.Accounts;
import com.ntm.accounts.entity.Customers;
import com.ntm.accounts.exception.CustomerAlreadyExistedException;
import com.ntm.accounts.exception.ResourceNotFoundException;
import com.ntm.accounts.mappers.AccountMapper;
import com.ntm.accounts.mappers.CustomerMapper;
import com.ntm.accounts.repository.AccountsRepository;
import com.ntm.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements IAccountService{

    private CustomerRepository customerRepository;
    private AccountsRepository accountsRepository;


    @Override
    public void createAccount(CustomerDto customerDto) {
        Customers customer = CustomerMapper.convertDtoToEntity(customerDto , new Customers());

        Optional<Customers> customerExists = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(customerExists.isPresent()){
            throw new CustomerAlreadyExistedException("Customer Existed with given Mobile Number : " + customerDto.getMobileNumber());
        }
        customer.setCreatedBy("Anonymous");
        customer.setCreatedAt(LocalDateTime.now());
        Customers savedCustomer = customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));

    }

    /**
     *
     * @param mobileNumber - Input Mobile Number
     * @return Customer Details with given mobile number
     */
    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
        Customers customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "Mobile Number", String.valueOf(mobileNumber)));

        Accounts account = accountsRepository.findByCustomerId(customer.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Account", "Mobile Number", String.valueOf(mobileNumber)));


        CustomerDto customerDto = CustomerMapper.convertEntityToDto(customer,new CustomerDto());
        AccountsDto accountsDto = AccountMapper.convertEntityToDto(account , new AccountsDto());

        customerDto.setAccountsDto(accountsDto);
        return customerDto;
    }

    /**
     *
     * @param customerDto - Input CustomerDetails for update
     * @return boolean based on update on DB
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean updated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if(accountsDto != null) {
            Accounts account = accountsRepository.findById(accountsDto.getAccountNumber())
                    .orElseThrow(() -> new ResourceNotFoundException("Account", "Account Number", customerDto.getAccountsDto().getAccountNumber().toString()));

            AccountMapper.convertDtoToEntity(accountsDto,account);
            account = accountsRepository.save(account);

            Long customerId = account.getCustomerId();

            Customers customers = customerRepository.findById(account.getCustomerId())
                    .orElseThrow(()->new ResourceNotFoundException("Customer", "Customer Number", customerId.toString()));
            CustomerMapper.convertDtoToEntity(customerDto , customers);
            customerRepository.save(customers);
            updated = true;
        }

        return updated;
    }

    /**
     *
     * @param customer
     * @return new account details
     */

    public Accounts createNewAccount(Customers customer){

        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long AcctNumber = 1000000000L + new Random().nextInt(900000000);
        newAccount.setAccountNumber(AcctNumber);
        newAccount.setAccountType(AccountsConstants.savings);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedBy("Anonymous");
        newAccount.setCreatedAt(LocalDateTime.now());
        return newAccount;
    }

    /**
     *
     * @param mobileNumber
     * @return boolean based on the mobile Number provided
     */

    @Override
    public boolean deleteAccount(String mobileNumber) {
        Customers customer = customerRepository.findByMobileNumber(mobileNumber)
                            .orElseThrow(()-> new ResourceNotFoundException("Customer","Mobile Number", mobileNumber));

        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());

        return true;
    }
}
