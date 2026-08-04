package com.example.demo.service;

import com.example.demo.dto.CandidateDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CandidateService {
    CandidateDTO createCandidate (CandidateDTO candidateDTO);
    List<CandidateDTO> getAllCandidates();
    CandidateDTO deleteCandidateById (Long id);
    CandidateDTO getCandidateById (Long id);
    CandidateDTO updateCandidateInfo (Long id, CandidateDTO candidateDTO);
}
