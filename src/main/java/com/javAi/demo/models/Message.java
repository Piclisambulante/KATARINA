package com.javAi.demo.models;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "messages")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phoneNumber;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    private Direction direction;

    private LocalDateTime createdAt;

    // OBRIGATÓRIO PARA JPA
    public Message() {
        this.createdAt = LocalDateTime.now();
    }

    // (opcional, mas útil)
    public Message(String phoneNumber, String content, Direction direction) {
        this.phoneNumber = phoneNumber;
        this.content = content;
        this.direction = direction;
        this.createdAt = LocalDateTime.now();
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getContent() {
        return content;
    }

    public Direction getDirection() {
        return direction;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // setters
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }
}
