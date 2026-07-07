package com.example.service;


import com.example.entity.Account;
import com.example.entity.AccountTransaction;
import com.example.entity.enums.TransactionType;
import com.example.repository.AccountRepository;
import com.example.repository.AccountTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
public class AccountTransactionService {

    @Autowired
    private AccountTransactionRepository accountTransactionRepository;

    @Autowired
    private AccountRepository accountRepository;
    
    @Transactional
    public Mono<AccountTransaction> createAccountTransaction(AccountTransaction accountTransaction) {
    	if(accountTransaction.getTransactionType() == TransactionType.DEPOSIT) {
	    	return Mono.fromCallable(() -> accountRepository.findByAccountNumber(accountTransaction.getAccountNumber())
	                .orElseThrow(() -> new RuntimeException("Account not found with number: " + accountTransaction.getAccountNumber())))
	        .flatMap(account -> {
	            account.setAmount(account.getAmount().add(accountTransaction.getAmount()));
	            return Mono.fromCallable(() -> accountRepository.save(account));
	        })
	        .flatMap(updatedAccount -> Mono.fromCallable(() -> accountTransactionRepository.save(accountTransaction)));
    	}else if(accountTransaction.getTransactionType() == TransactionType.WITHDRAWAL) {
    		return Mono.fromCallable(() -> accountRepository.findByAccountNumber(accountTransaction.getAccountNumber())
	                .orElseThrow(() -> new RuntimeException("Account not found with number: " + accountTransaction.getAccountNumber())))
	        .flatMap(account -> {
	            account.setAmount(account.getAmount().subtract(accountTransaction.getAmount()));
	            return Mono.fromCallable(() -> accountRepository.save(account));
	        })
	        .flatMap(updatedAccount -> Mono.fromCallable(() -> accountTransactionRepository.save(accountTransaction)));
    	}else if(accountTransaction.getTransactionType() == TransactionType.TRANSFER) {
    		
			
			Mono<Account> sourceAccountMono = Mono.fromCallable(() -> accountRepository.findByAccountNumber(accountTransaction.getAccountNumber())
					.orElseThrow(() -> new RuntimeException("Source account not found with number: " + accountTransaction.getAccountNumber())))
					.flatMap(sourceAccount -> {
						sourceAccount.setAmount(sourceAccount.getAmount().subtract(accountTransaction.getAmount()));
						return Mono.fromCallable(() -> accountRepository.save(sourceAccount));
					});

			
			Mono<Account> destinationAccountMono = Mono.fromCallable(() -> accountRepository.findByAccountNumber(accountTransaction.getDestinationAccountNumber())
					.orElseThrow(() -> new RuntimeException("Destination account not found with number: " + accountTransaction.getDestinationAccountNumber())))
					.flatMap(destinationAccount -> {
						destinationAccount.setAmount(destinationAccount.getAmount().add(accountTransaction.getAmount()));
						return Mono.fromCallable(() -> accountRepository.save(destinationAccount));
					});

			return Mono.zip(sourceAccountMono, destinationAccountMono, (source, dest) -> accountTransaction)
					.flatMap(tx -> Mono.fromCallable(() -> accountTransactionRepository.save(tx)));
    	}
    	
    	return Mono.fromCallable(() -> accountTransactionRepository.save(accountTransaction));
    }

    
    public Flux<AccountTransaction> findByAccountNumber(String accountNumber) {
        // Assuming the repository returns a List<AccountTransaction>
        return Flux.fromIterable(accountTransactionRepository.findByAccountNumber(accountNumber));
    }
    
    public Mono<AccountTransaction> getAccountTransactionById(String id) {
        return Mono.fromCallable(() -> accountTransactionRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Account Transaction not found with id: " + id)));
    }

    public Flux<AccountTransaction> getAllAccountTransactions() {
        return Flux.fromIterable(accountTransactionRepository.findAll());
    }

    @Transactional
    public Mono<AccountTransaction> updateAccountTransaction(AccountTransaction accountTransaction) {
        return getAccountTransactionById(accountTransaction.getId())
                .flatMap(existingTransaction -> Mono.fromCallable(() -> accountTransactionRepository.save(accountTransaction)));
    }

    @Transactional
    public Mono<String> deleteAccountTransaction(String id) {
        return Mono.fromCallable(() -> {
            accountTransactionRepository.deleteById(id);
            return "Account Transaction has been deleted.";
        });
    }
}
