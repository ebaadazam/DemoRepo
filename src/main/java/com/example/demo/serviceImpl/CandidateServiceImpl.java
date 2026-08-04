package com.example.demo.serviceImpl;

import com.example.demo.dto.CandidateDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.mapper.CandidateMapper;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.service.CandidateService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateServiceImpl(CandidateRepository candidateRepository) {
        this.candidateRepository=candidateRepository;
    }

    @Override
    public CandidateDTO createCandidate(CandidateDTO candidateDTO) {
        Candidate candidate = CandidateMapper.mapToCandidate(candidateDTO);
        Candidate savedCandidate = candidateRepository.save(candidate);
        return CandidateMapper.mapToCandidateDTO(savedCandidate);
    }

    @Override
    public List<CandidateDTO> getAllCandidates() {
        List<Candidate> candidates = candidateRepository.findAll();
        return candidates.stream()
                .map(CandidateMapper::mapToCandidateDTO)
                .toList();
    }

    @Override
    public CandidateDTO deleteCandidateById(Long id) {
        Candidate candidate = candidateRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found with id: " + id));
        candidateRepository.deleteById(id);
        return CandidateMapper.mapToCandidateDTO(candidate);
    }

    @Override
    public CandidateDTO getCandidateById(Long id) {
        Candidate candidate =
                candidateRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Candidate with id:" + id + " does not exists."));
        return CandidateMapper.mapToCandidateDTO(candidate);
    }

    @Override
    public CandidateDTO updateCandidateInfo(Long id, CandidateDTO candidateDTO) {
        Candidate candidate =
                candidateRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Candidate with id: " + id + " does not exists."));
        candidate.setCandidateName(candidateDTO.getCandidateName());
        candidate.setCandidateEmail(candidateDTO.getCandidateEmail());
        candidate.setPhoneNumber(candidateDTO.getPhoneNumber());
        candidate.setQualification(candidateDTO.getQualification());
        candidate.setExperience(candidateDTO.getExperience());
        candidate.setInterestedRole(candidateDTO.getInterestedRole());

        Candidate updatedCandidate = candidateRepository.save(candidate);

        return CandidateMapper.mapToCandidateDTO(updatedCandidate);
    }

}
