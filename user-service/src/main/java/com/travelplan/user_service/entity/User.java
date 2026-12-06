package com.travelplan.user_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 30)
    private String phone;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, length = 20)
    private String role;

    @Column(nullable = false)
    private boolean enabled = true;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;

        if (role == null || role.isBlank()) {
            role = "USER";
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public User() {}

    public Long getId() { 
        return id; 
    }

    public String getFirstName() { 
        return firstName; 
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() { 
        return lastName; 
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() { 
        return email; 
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() { 
        return phone; 
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() { 
        return password; 
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() { 
        return role; 
    }
    
    public void setRole(String role) {
        this.role = role;
    }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
}