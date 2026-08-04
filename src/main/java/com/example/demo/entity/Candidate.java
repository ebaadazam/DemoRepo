package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="candidate_name")
    private String candidateName;

    @Column(name="candidate_email")
    private String candidateEmail;

    @Column(name="phone_number")
    private double phoneNumber;

    @Column(name="qualification")
    private String qualification;

    @Column(name="role_applied_for")
    private String interestedRole;

    @Column(name="experience_in_years")
    private float experience;
}
