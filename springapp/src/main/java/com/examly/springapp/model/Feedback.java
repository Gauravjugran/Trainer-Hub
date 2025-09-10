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
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long feedbackId;
    private String feedbackText;
    private LocalDate date=LocalDate.now();

    @ManyToOne()
    @JoinColumn(name = "userId", nullable = false)
    private User user;

    @ManyToOne()
    @JoinColumn(name = "trainerId", nullable = true)
    private Trainer trainer;

    private String category;
}
