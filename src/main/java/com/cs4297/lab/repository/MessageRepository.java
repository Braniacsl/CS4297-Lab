package com.cs4297.lab.repository;

import com.cs4297.lab.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/**
 * Extends JpaRepository which handles basic CRUD operations
 */
@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
}
