package com.javAi.demo.repository;

import com.javAi.demo.models.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findTop10ByPhoneNumberOrderByCreatedAtDesc(String phoneNumber);
}