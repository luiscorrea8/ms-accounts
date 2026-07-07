package com.example.entity;


import com.example.entity.enums.TransactionType;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "account_transactions")
@Data
public class AccountTransaction {
    @Id
    private String id;

    @Field(name = "account_number")
    private String accountNumber;

    @Field(name = "transaction_type")
    private TransactionType transactionType;

    @Field(name = "amount")
    private BigDecimal amount;

    private LocalDateTime timestamp;

    @Field(name = "destination_account_number")
    private String destinationAccountNumber;

    @Field(name = "commission_charge")
    private BigDecimal commissionCharge;


}