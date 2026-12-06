package com.findly.model;
import jakarta.persistence.*; import java.time.*;
@Entity @Table(name="claims") public class Claim { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne(optional=false) public Item item; @ManyToOne(optional=false) public User claimant; @Column(nullable=false,length=1500) public String explanation; public String status="PENDING"; @Column(length=1000) public String adminNotes; public LocalDateTime createdAt=LocalDateTime.now(); public Claim(){} }
