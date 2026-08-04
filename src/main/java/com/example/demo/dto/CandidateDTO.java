package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CandidateDTO {
    private Long id;
    private String candidateName;
    private String candidateEmail;
    private double phoneNumber;
    private String qualification;
    private String interestedRole;
    private float experience;
}
