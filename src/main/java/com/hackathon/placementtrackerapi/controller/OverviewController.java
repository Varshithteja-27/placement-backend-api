package com.hackathon.placementtrackerapi.controller;

import com.hackathon.placementtrackerapi.dto.OverviewDTO;
import com.hackathon.placementtrackerapi.model.User;
import com.hackathon.placementtrackerapi.repository.ApplicationRepository;
import com.hackathon.placementtrackerapi.repository.OpportunityRepository;
import com.hackathon.placementtrackerapi.repository.UserRepository;
import com.hackathon.placementtrackerapi.service.SkillGapService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/overview")
@RequiredArgsConstructor
public class OverviewController {

    private final UserRepository userRepository;
    private final OpportunityRepository opportunityRepository;
    private final ApplicationRepository applicationRepository;
    private final SkillGapService skillGapService;

    @GetMapping("/{studentId}")
    public OverviewDTO getOverview(@PathVariable Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        var opportunities = opportunityRepository.findAll();
        int topMatch = opportunities.stream()
                .mapToInt(opp -> skillGapService.analyze(student, opp).getMatchPercentage())
                .max()
                .orElse(0);

        return OverviewDTO.builder()
                .studentName(student.getName())
                .totalOpportunities(opportunities.size())
                .targetRoleMatchPercentage(topMatch)
                .applicationsCount(applicationRepository.findByStudentId(studentId).size())
                .build();
    }
}