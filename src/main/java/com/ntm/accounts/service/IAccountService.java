package com.ntm.accounts.service;

import com.ntm.accounts.dto.AccountsDto;
import com.ntm.accounts.dto.CustomerDto;

public interface IAccountService {

    /**
     *
     * @param customer
     */
    public void createAccount(CustomerDto customer);

    /**
     *
     * @param mobileNumber - Input Mobile Number
     * @return Customer Details based on given mobile Number
     */

    CustomerDto fetchAccount(String mobileNumber);
    /**
     *
     * @param customerDto - Input CustomerDetails for update
     * @return boolean values based on Customer Details updated on DB
     */

    boolean updateAccount(CustomerDto customerDto);

    /**
     *
     * @param mobileNumber - Input Mobile Number
     * @return boolean value based on given mobile Number
     */
    boolean deleteAccount(String mobileNumber);
}
