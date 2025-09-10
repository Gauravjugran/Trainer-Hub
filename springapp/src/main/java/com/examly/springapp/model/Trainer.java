package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Data
@Entity
public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long trainerId;
    private String name;
    private String email;
    private String phone;
    private String expertise;
    private String experience;
    private String certification;
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String resume;
    private LocalDate joiningDate=LocalDate.now();
    private String status="Active";
}