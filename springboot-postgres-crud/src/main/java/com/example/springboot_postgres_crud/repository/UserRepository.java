package com.example.springboot_postgres_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_postgres_crud.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByFname(String fname);
}

//repository is the bridge between database and service.
//Spring Data JPA automatically creates SQL queries for you.