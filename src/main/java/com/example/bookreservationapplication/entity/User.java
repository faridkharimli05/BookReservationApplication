package com.example.bookreservationapplication.entity;

import com.example.bookreservationapplication.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private Boolean active;

    @Enumerated(EnumType.STRING)
    private Role role;
}