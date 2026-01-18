package com.booking.entity;

import com.booking.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Author: abhinandan
 * Date: 18/01/26
 * <p>
 * Class Name: User
 */
@Entity
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password; // BCrypt hash

    @Enumerated(EnumType.STRING)
    private Role role;
}
