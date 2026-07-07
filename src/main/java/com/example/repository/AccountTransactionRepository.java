package com.example.repository;


import com.example.entity.AccountTransaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountTransactionRepository extends MongoRepository<AccountTransaction, String> {

    List<AccountTransaction> findByAccountNumber(String accountNumber);

    List<AccountTransaction> findTop10ByAccountNumberOrderByTimestampDesc(String accountNumber);
}