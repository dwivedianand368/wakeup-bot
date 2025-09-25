package com.wakeup.wakeup.entitites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {

    @Id
    private String id;

    private String name;

    private String message;

    @Column(unique = true)
    private String phoneNumber;

    private String keyword;

    private String frequency;

    private int retryCount = 0;

    private String Status;
}
