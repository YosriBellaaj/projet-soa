package com.findly.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="users") public class User { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false) public String fullName; @Column(nullable=false,unique=true) public String email; @com.fasterxml.jackson.annotation.JsonIgnore @Column(nullable=false) public String passwordHash; @Enumerated(EnumType.STRING) public Role role=Role.USER; public LocalDateTime createdAt=LocalDateTime.now(); public User(){} }
