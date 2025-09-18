package com.marcus.submission.application.application.repository.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;

@Data
@Getter
@Entity
@Table(name="user")
public class UserEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;
    private String name;
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
    private String addressTown;
    private String addressCounty;
    private String addressPostcode;
    private String phoneNumber;
    private String email;
    private LocalDateTime createdTimestamp;
    private LocalDateTime updatedTimestamp;

    public UserEntity() {

    }
}
