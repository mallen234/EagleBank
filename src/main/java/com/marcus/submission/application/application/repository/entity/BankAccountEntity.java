package com.marcus.submission.application.application.repository.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;

@Data
@Getter
@Entity
@Table(name="bank_account")
public class BankAccountEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;
    
    @Column(unique = true)
    private String accountNumber;
    private String sortCode;
    private String name;
    private String accountType;
    private Double balance;
    private String currency;
    private LocalDateTime createdTimestamp;
    private LocalDateTime updatedTimestamp;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    public BankAccountEntity() {
    }
}