package com.hackathon.placementtrackerapi.controller;

import com.hackathon.placementtrackerapi.dto.ApplyRequestDTO;
import com.hackathon.placementtrackerapi.dto.MissingSkillDTO;
import com.hackathon.placementtrackerapi.dto.SkillGapReportDTO;
import com.hackathon.placementtrackerapi.model.Application;
import com.hackathon.placementtrackerapi.model.ApplicationStatus;
import com.hackathon.placementtrackerapi.model.Opportunity;
import com.hackathon.placementtrackerapi.model.User;
import com.hackathon.placementtrackerapi.repository.ApplicationRepository;
import com.hackathon.placementtrackerapi.repository.OpportunityRepository;
import com.hackathon.placementtrackerapi.repository.UserRepository;
import com.hackathon.placementtrackerapi.service.SkillGapService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final OpportunityRepository opportunityRepository;
    private final SkillGapService skillGapService;

    @PostMapping
    public Application apply(@RequestBody ApplyRequestDTO request) {
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Opportunity opportunity = opportunityRepository.findById(request.getOpportunityId())
                .orElseThrow(() -> new RuntimeException("Opportunity not found"));

        SkillGapReportDTO report = skillGapService.analyze(student, opportunity);
        String missingCsv = report.getMissingSkills().stream()
                .map(MissingSkillDTO::getName)
                .collect(Collectors.joining(", "));

        Application application = Application.builder()
                .studentId(student.getId())
                .opportunityId(opportunity.getId())
                .matchPercentage(report.getMatchPercentage())
                .missingSkillsCsv(missingCsv)
                .status(ApplicationStatus.APPLIED)
                .appliedAt(Instant.now())
                .build();

        return applicationRepository.save(application);
    }

    @GetMapping("/student/{studentId}")
    public List<Application> getStudentApplications(@PathVariable Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }
}