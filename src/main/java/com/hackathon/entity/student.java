package com.hackathon.entity;

import java.security.Timestamp;
import java.sql.Date;
import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "student")
public class student {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El numero de dni es obligatorio")
    @Column(nullable = false)
    private Integer dni;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String firstName;
    
    @NotNull(message = "El apellido es obligatorio")
    @Column(nullable = false)
    private String lastName;
    
    @NotNull(message = "El numero de promocion es obligatorio")
    @Column(nullable = false)
    private Integer promotion;

    
    public student() {
    }
    
    public student(Integer dni, String firstName, String lastName, Integer promotion) {
        this.dni = dni;
        this.firstName = firstName;
        this.lastName = lastName;
        this.promotion = promotion;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getdni() {
        return dni;
    }
    
    public void setdni(Integer dni) {
        this.dni = dni;
    }
    
    public String getfirstName() {
        return firstName;
    }
    
    public void setfirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getlastName() {
        return firstName;
    }
    
    public void setlastName(String lastName) {
        this.lastName = lastName;
    }
    
    public Integer getpromotion() {
        return promotion;
    }
    
    public void setpromotion(Integer promotion) {
        this.promotion = promotion;
    }
    
}

