package com.example.entity;


import com.example.entity.enums.AccountType;
import com.example.entity.enums.Status;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.util.List;

@Document(collection = "accounts")
@Data
public class Account {

    @Id
    private String id;

    @Field(name = "account_number")
    private String accountNumber;

    @Field(name = "customer_id")
    private String customerId;

    @Field(name = "account_type")
    private AccountType accountType;

    @Field(name = "monthly_movements_limit")
    private Integer monthlyMovementsLimit;

    @Field(name = "maintenance_commission")
    private BigDecimal maintenanceCommission;

    @Field(name = "amount")
    private BigDecimal amount;

    @Field(name = "specific_day_of_month")
    private Integer specificDayOfMonth;

    @Field(name = "status")
    private Status status;

    @Field(name = "holders")
    private List<Holder> holders;

    @Field(name = "authorized_signatories")
    private List<AuthorizedSignatory> authorizedSignatories;

    
}