package com.example.examplegeneric.user.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name="user")
public class User {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private String Id;

    private String username;
    private String email;
    private String phoneNumber;
    private String password;

    @Builder
    public User(String username, String email, String phoneNumber, String password) {
        this.username = username;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }
}
