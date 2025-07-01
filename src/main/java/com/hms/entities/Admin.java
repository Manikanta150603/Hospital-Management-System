package com.hms.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-generate primary key
    private Long id;

    private String mailId;
    private String password;

    // Default Constructor
    public Admin() {}

    // Parameterized Constructor
    public Admin(String mailId, String password) {
        this.mailId = mailId;
        this.password = password;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id=" + id +
                ", mailId='" + mailId + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
