package com.example.service;


import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.entity.enums.CustomerType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {
	private final WebClient webClient;

    public CustomerService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:9876/ms-customers/api/customers").build();
    }

    public Mono<CustomerType> getCustomerById(String customerId) {
        return this.webClient
            .get()
            .uri("/getCustomerTypeById/{id}", customerId)
            .retrieve()
            .bodyToMono(CustomerType.class);
    }

}
