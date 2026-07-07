package com.example.entity;

import com.example.entity.enums.Status;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;


@Document(collection = "authorized_signatories")
@Data
public class AuthorizedSignatory {
    @Id
    private String id;

    @Field(name = "name")
    private String name;

    @Field(name = "status")
    private Status status;
}