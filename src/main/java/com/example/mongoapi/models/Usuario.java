package com.example.mongoapi.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Document(collation = "usuarios")
public class Usuario {
    @Id
    private String id;
    private String nome;
    private String email;
}
