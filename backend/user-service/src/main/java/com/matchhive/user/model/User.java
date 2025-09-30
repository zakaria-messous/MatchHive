package com.matchhive.user.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;   // prénom

    @Column(nullable = false)
    private String lastName;    // nom

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column
    private String phoneNumber; // numéro de téléphone (optionnel)

    @Column(nullable = false)
    private String role;        // ex: ADMIN, CANDIDATE, COMPANY
}
