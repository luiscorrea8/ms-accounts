package com.example.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.entity.Account;
import com.example.entity.enums.AccountType;
import com.example.entity.enums.CustomerType;
import com.example.service.AccountService;
import com.example.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.math.BigDecimal;
import java.net.URI;


@RestController
@RequestMapping("/api/accounts")
@Slf4j
public class AccountController {

    @Autowired
	AccountService accountService;

	@Autowired
	CustomerService customerService;

	@PostMapping("/create")
	public Mono<ResponseEntity<Account>> createAccount(@RequestBody Account accountCreate) {
		log.info("Creating account: {}", accountCreate);

		return customerService.getCustomerById(accountCreate.getCustomerId())
			.flatMap(customerType -> {
				Mono<Account> accountMono = Mono.empty();

				if (accountCreate.getAccountType() == AccountType.SAVINGS) {
					accountCreate.setMaintenanceCommission(BigDecimal.valueOf(0.0));
					accountCreate.setMonthlyMovementsLimit(500);
					if (customerType == CustomerType.PERSONAL) {
						accountMono = accountService.findByCustomerIdAndAccountType(accountCreate.getCustomerId(), AccountType.SAVINGS)
							.hasElements()
							.flatMap(hasAccount -> {
								if (hasAccount) {
									return Mono.error(new IllegalArgumentException("A personal customer can only have one savings account."));
								}
								return accountService.createAccount(accountCreate);
							});
					} else if (customerType == CustomerType.ENTERPRISE) {
						return Mono.error(new IllegalArgumentException("A enterprise customer can't have a savings account."));
					}
				} else if (accountCreate.getAccountType() == AccountType.CURRENT) {
					accountCreate.setMaintenanceCommission(BigDecimal.valueOf(1.0));
					accountCreate.setMonthlyMovementsLimit(0);
					if (customerType == CustomerType.PERSONAL) {
						accountMono = accountService.findByCustomerIdAndAccountType(accountCreate.getCustomerId(), AccountType.CURRENT)
							.hasElements()
							.flatMap(hasAccount -> {
								if (hasAccount) {
									return Mono.error(new IllegalArgumentException("A personal customer can only have one current account."));
								}
								return accountService.createAccount(accountCreate);
							});
					} else if (customerType == CustomerType.ENTERPRISE) {
						if (accountCreate.getHolders() == null || accountCreate.getHolders().isEmpty()) {
							return Mono.error(new IllegalArgumentException("A enterprise customer the checking account must have account holders."));
						}
						accountMono = accountService.createAccount(accountCreate);
					}
				} else if (accountCreate.getAccountType() == AccountType.FIXED_TERM) {
					accountCreate.setMaintenanceCommission(BigDecimal.valueOf(1.0));
					if (accountCreate.getSpecificDayOfMonth() <= 0) {
						return Mono.error(new IllegalArgumentException("For FIXED_TERM accounts, 'specificDayOfMonth' must be provided."));
					}
					if (customerType == CustomerType.ENTERPRISE) {
						return Mono.error(new IllegalArgumentException("A enterprise customer can't have a fixed term account."));
					}
					accountMono = accountService.createAccount(accountCreate);
				}
				return accountMono;
			})
			.map(createdAccount -> ResponseEntity.created(URI.create("/api/accounts/" + createdAccount.getId())).body(createdAccount));
	}

	@GetMapping("/getById/{id}")
	public Mono<ResponseEntity<Account>> getAccountById(@PathVariable String id) {
		log.info("Getting account by id: {}", id);
		return accountService.getAccountById(id)
				.map(ResponseEntity::ok)
				.defaultIfEmpty(ResponseEntity.notFound().build());
	}

	@GetMapping("/all")
	@ResponseStatus(HttpStatus.OK)
	public Flux<Account> getAllAccounts() {
		log.info("Getting all accounts");
		return accountService.getAllAccounts();
	}

	@PutMapping("/update")
	public Mono<ResponseEntity<Account>> updateAccount(@RequestBody Account account) {
		log.info("Updating account: {}", account);
		return accountService.updateAccount(account)
				.map(ResponseEntity::ok)
				.defaultIfEmpty(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/delete/{id}")
	public Mono<ResponseEntity<String>> deleteAccount(@PathVariable String id) {
		log.info("Deleting account with id: {}", id);
		return accountService.deleteAccount(id)
				.map(ResponseEntity::ok)
				.defaultIfEmpty(ResponseEntity.notFound().build());
	}
}