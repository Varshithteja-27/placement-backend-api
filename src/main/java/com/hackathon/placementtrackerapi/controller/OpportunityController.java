package com.hackathon.placementtrackerapi.controller;

import com.hackathon.placementtrackerapi.dto.SkillGapReportDTO;
import com.hackathon.placementtrackerapi.model.Opportunity;
import com.hackathon.placementtrackerapi.model.User;
import com.hackathon.placementtrackerapi.repository.OpportunityRepository;
import com.hackathon.placementtrackerapi.repository.UserRepository;
import com.hackathon.placementtrackerapi.service.SkillGapService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/opportunities")
@RequiredArgsConstructor
public class OpportunityController {

    private final OpportunityRepository opportunityRepository;
    private final UserRepository userRepository;
    private final SkillGapService skillGapService;

    @GetMapping
    public List<Opportunity> getAllOpportunities(@RequestParam(required = false) String type) {
        if (type != null && !type.isBlank()) {
            return opportunityRepository.findByOpportunityTypeIgnoreCase(type);
        }
        return opportunityRepository.findAll();
    }

    @PostMapping
    public Opportunity createOpportunity(@RequestBody Opportunity opportunity) {
        return opportunityRepository.save(opportunity);
    }

    @GetMapping("/recommended")
    public List<SkillGapReportDTO> getRecommended(@RequestParam(defaultValue = "1") Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return opportunityRepository.findAll().stream()
                .map(opp -> skillGapService.analyze(student, opp))
                .sorted(Comparator.comparingInt(SkillGapReportDTO::getMatchPercentage).reversed())
                .toList();
    }

    @GetMapping("/{id}/skill-gap")
    public SkillGapReportDTO getSkillGap(
            @PathVariable Long id,
            @RequestParam(defaultValue = "1") Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Opportunity opportunity = opportunityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Opportunity not found"));

        return skillGapService.analyze(student, opportunity);
    }
}