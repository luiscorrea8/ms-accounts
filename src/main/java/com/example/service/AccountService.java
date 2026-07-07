
package com.example.service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Service
public class AccountService {
    @Autowired
	AccountRepository accountRepository;

	public Mono<Account> createAccount(Account account) {
		return Mono.fromCallable(() -> accountRepository.save(account));
	}

	public Flux<Account> findByCustomerIdAndAccountType(String customerId, com.example.entity.enums.AccountType accountType) {
		return Flux.fromIterable(accountRepository.findByCustomerIdAndAccountType(customerId, accountType));
	}

	public Mono<Account> getAccountById(String id) {
		return Mono.fromCallable(() -> accountRepository.findById(id)
						.orElseThrow(() -> new RuntimeException("Account not found with id: " + id)));
	}


	// The method now correctly handles an Optional<Account> from the repository.
	// It is converted to a Mono, which is suitable for zero or one item.
	public Mono<Account> findByAccountNumber(String accountNumber) {
		return Mono.justOrEmpty(accountRepository.findByAccountNumber(accountNumber));
	}

	public Flux<Account> getAllAccounts() {
		return Flux.fromIterable(accountRepository.findAll());
	}

	public Mono<Account> updateAccount(Account account) {
		// Usamos getAccountById para asegurar que la cuenta existe antes de actualizar
		return getAccountById(account.getId())
				.flatMap(existingAccount -> Mono.fromCallable(() -> accountRepository.save(account)));
	}

	public Mono<String> deleteAccount(String id) {
		return Mono.fromCallable(() -> {
			accountRepository.deleteById(id);
			return "Account has been deleted.";
		});
	}
}