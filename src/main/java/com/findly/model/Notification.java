package com.findly.model;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(name="notifications") public class Notification { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne(optional=false) public User user; public String title; @Column(length=1000) public String message; public boolean isRead; public LocalDateTime createdAt=LocalDateTime.now(); public Notification(){} }
