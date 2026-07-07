package com.example.repository;

import com.example.entity.Account;
import com.example.entity.enums.AccountType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends MongoRepository<Account, String> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByCustomerId(String customerId);

    List<Account> findByAccountType(AccountType accountType);

    List<Account> findByCustomerIdAndAccountType(String customerId, AccountType accountType);
}