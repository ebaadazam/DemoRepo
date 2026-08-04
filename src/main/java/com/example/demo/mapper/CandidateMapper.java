package com.example.demo.mapper;

import com.example.demo.dto.CandidateDTO;
import com.example.demo.entity.Candidate;

public class CandidateMapper {

    public static CandidateDTO mapToCandidateDTO(Candidate candidate){

        CandidateDTO dto = new CandidateDTO();

        dto.setId(candidate.getId());
        dto.setCandidateName(candidate.getCandidateName());
        dto.setCandidateEmail(candidate.getCandidateEmail());
        dto.setPhoneNumber(candidate.getPhoneNumber());
        dto.setQualification(candidate.getQualification());
        dto.setInterestedRole(candidate.getInterestedRole());
        dto.setExperience(candidate.getExperience());

        return dto;
    }

    public static Candidate mapToCandidate(CandidateDTO dto){

        Candidate candidate = new Candidate();

        candidate.setId(dto.getId());
        candidate.setCandidateName(dto.getCandidateName());
        candidate.setCandidateEmail(dto.getCandidateEmail());
        candidate.setPhoneNumber(dto.getPhoneNumber());
        candidate.setQualification(dto.getQualification());
        candidate.setInterestedRole(dto.getInterestedRole());
        candidate.setExperience(dto.getExperience());

        return candidate;
    }
}
