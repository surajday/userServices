package com.example.userServices.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
//@Table(name = "user_session", schema = "user")
@Table(name = "user_session", schema = "\"user\"")
@Data
public class UserSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String uuid;

    private Long userId;

    @Column(length = 1000)
    private String jwt;

    private Boolean isActive = true;

    private LocalDateTime updatedAt;

    private LocalDateTime expiresAt;
}