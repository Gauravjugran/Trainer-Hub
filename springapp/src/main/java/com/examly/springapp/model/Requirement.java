package com.examly.springapp.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Requirement {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long requirementId;
    private String title;
    private String description;
    private String department;
    private LocalDate postedDate=LocalDate.now();
    private String status="Open";
    private String duration;
    private String mode;
    private String location;
    private String skillLevel;
    private long budget;
    private String priority;
    @ManyToOne()
    @JoinColumn(name = "trainer_id", nullable = true)
    private Trainer trainer;
}