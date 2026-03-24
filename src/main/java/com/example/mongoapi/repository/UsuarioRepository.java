package com.example.mongoapi.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.mongoapi.models.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    
}