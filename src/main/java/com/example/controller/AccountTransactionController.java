package com.example.controller;


import com.example.entity.AccountTransaction;
import com.example.service.AccountTransactionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.time.LocalDateTime;


@RestController
@RequestMapping("/api/accountstransaction")
@Slf4j
public class AccountTransactionController {
	
    @Autowired
    AccountTransactionService accountTransactionService;

    @PostMapping("/create")
    public Mono<ResponseEntity<AccountTransaction>> createAccountTransaction(@RequestBody AccountTransaction accountTransaction) {
    	LocalDateTime timestamp = LocalDateTime.now();
    	accountTransaction.setTimestamp(timestamp);
    	log.info("Creating account transaction: {}", accountTransaction);

        return accountTransactionService.createAccountTransaction(accountTransaction)
                .map(createdTransaction -> ResponseEntity
                        .created(URI.create("/api/accountstransaction/getById/" + createdTransaction.getId()))
                        .body(createdTransaction));
    }


    @GetMapping("/findByAccountNumber/{accountNumber}")
    @ResponseStatus(HttpStatus.OK)
    public Flux<AccountTransaction> getByAccountNumber(@PathVariable String accountNumber) {
        log.info("Getting account transaction by account number: {}", accountNumber);
        return accountTransactionService.findByAccountNumber(accountNumber);
    }


    @GetMapping("/getById/{id}")
    public Mono<ResponseEntity<AccountTransaction>> getAccountTransactionById(@PathVariable String id) {
        log.info("Getting account transaction by id: {}", id);
        return accountTransactionService.getAccountTransactionById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public Flux<AccountTransaction> getAllAccountTransactions() {
        log.info("Getting all account transactions");
        return accountTransactionService.getAllAccountTransactions();
    }

    @PutMapping("/update")
    public Mono<ResponseEntity<AccountTransaction>> updateAccountTransaction(@RequestBody AccountTransaction accountTransaction) {
        log.info("Updating account transaction: {}", accountTransaction);
        return accountTransactionService.updateAccountTransaction(accountTransaction)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public Mono<ResponseEntity<String>> deleteAccountTransaction(@PathVariable String id) {
        log.info("Deleting account transaction with id: {}", id);
        return accountTransactionService.deleteAccountTransaction(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

}