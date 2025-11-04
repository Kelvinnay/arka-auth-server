package com.arka.authserver.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table(name = "auth.users")
@Getter
@Setter
public class User {
    @Id
    private Long id;
    @Column("username")
    private String username;

    @Column("first_name")
    private String firstName;

    @Column("last_name")
    private String lastName;

    @Column("email")
    private String email;

    @Column("password_hash")
    private String passwordHash;

    @CreatedDate
    @Column("created_at")
    private LocalDateTime createdAt;

}
