package com.example.demo.controller;

import com.example.demo.dto.CandidateDTO;
import com.example.demo.service.CandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public ResponseEntity<CandidateDTO> createCandidate(@RequestBody CandidateDTO candidateDTO) {
        CandidateDTO savedcandidateDTO = candidateService.createCandidate(candidateDTO);
        return new ResponseEntity<>(savedcandidateDTO, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<CandidateDTO>> listAllCandidates() {
        List<CandidateDTO> candidateDTO = candidateService.getAllCandidates();
        return new ResponseEntity<>(candidateDTO, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCandidate(@PathVariable Long id) {
        CandidateDTO candidateDTO = candidateService.deleteCandidateById(id);
        String msg = "Account with the name (" + candidateDTO.getCandidateName() + ") has been deleted";
        return new ResponseEntity<>(msg, HttpStatus.ACCEPTED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidateDTO> getCandidateById(@PathVariable Long id) {
        CandidateDTO candidateDTO = candidateService.getCandidateById(id);
        return new ResponseEntity<>(candidateDTO, HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<CandidateDTO> updateCandidate(
            @PathVariable Long id,
            @RequestBody CandidateDTO candidateDTO) {

        CandidateDTO updatedCandidate =
                candidateService.updateCandidateInfo(id, candidateDTO);

        return ResponseEntity.ok(updatedCandidate);
    }

}
