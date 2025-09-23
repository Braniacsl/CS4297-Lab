package com.cs4297.lab.repository;

public interface UserRepository {
    void save(String name, String email);
    boolean existsByEmail(String email);
}

