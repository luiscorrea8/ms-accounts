package com.example.service;

import com.example.entity.Account;
import com.example.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void getAccountById_shouldReturnAccount_whenFound() {
        // Arrange
        Account account = new Account();
        account.setId("test-id");
        when(accountRepository.findById("test-id")).thenReturn(Optional.of(account));

        // Act
        Mono<Account> accountMono = accountService.getAccountById("test-id");

        // Assert
        StepVerifier.create(accountMono)
                .expectNextMatches(foundAccount -> foundAccount.getId().equals("test-id"))
                .verifyComplete();
    }

    @Test
    void getAccountById_shouldReturnError_whenNotFound() {
        // Arrange
        when(accountRepository.findById(anyString())).thenReturn(Optional.empty());

        // Act
        Mono<Account> accountMono = accountService.getAccountById("non-existent-id");

        // Assert
        StepVerifier.create(accountMono)
                .expectError(RuntimeException.class)
                .verify();
    }
}