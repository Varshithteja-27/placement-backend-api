package com.hackathon.placementtrackerapi.service;

import com.hackathon.placementtrackerapi.dto.MissingSkillDTO;
import com.hackathon.placementtrackerapi.dto.SkillGapReportDTO;
import com.hackathon.placementtrackerapi.model.Opportunity;
import com.hackathon.placementtrackerapi.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SkillGapService {

    private static final Map<String, String> LEARNING_TIPS = Map.of(
            "react", "Build a small dashboard with components, props, and state.",
            "typescript", "Add interfaces and strict types to an existing JS mini-app.",
            "spring boot", "Create a CRUD REST API with Spring Web and Spring Data JPA.",
            "sql", "Practice joins, aggregations, and indexing on sample tables.",
            "mysql", "Design normalized tables and write join queries.",
            "docker", "Write a Dockerfile and run your app in a container."
    );

    public SkillGapReportDTO analyze(User student, Opportunity opportunity) {
        Set<String> studentSkills = parseSkills(student.getSkillsCsv());
        List<String> requiredRaw = parseOrderedSkills(opportunity.getRequiredSkillsCsv());

        List<String> matchedSkills = new ArrayList<>();
        List<MissingSkillDTO> missingSkills = new ArrayList<>();

        for (String reqSkill : requiredRaw) {
            String normalized = reqSkill.toLowerCase(Locale.ROOT);
            if (studentSkills.contains(normalized)) {
                matchedSkills.add(reqSkill);
            } else {
                String tip = LEARNING_TIPS.getOrDefault(
                        normalized,
                        "Complete a short hands-on mini-project using " + reqSkill + "."
                );
                missingSkills.add(MissingSkillDTO.builder()
                        .name(reqSkill)
                        .status("TO_LEARN")
                        .learningTip(tip)
                        .build());
            }
        }

        int totalRequired = requiredRaw.size();
        int matchedCount = matchedSkills.size();
        int matchPercentage = totalRequired == 0
                ? 100
                : (int) Math.round((matchedCount * 100.0) / totalRequired);

        return SkillGapReportDTO.builder()
                .opportunityId(opportunity.getId())
                .opportunityTitle(opportunity.getTitle())
                .companyName(opportunity.getCompanyName())
                .opportunityType(opportunity.getOpportunityType())
                .compensationText(opportunity.getCompensationText())
                .matchPercentage(matchPercentage)
                .matchedCount(matchedCount)
                .totalRequiredCount(totalRequired)
                .matchedSkills(matchedSkills)
                .missingSkills(missingSkills)
                .build();
    }

    private Set<String> parseSkills(String csv) {
        Set<String> set = new HashSet<>();
        for (String skill : parseOrderedSkills(csv)) {
            set.add(skill.toLowerCase(Locale.ROOT));
        }
        return set;
    }

    private List<String> parseOrderedSkills(String csv) {
        if (csv == null || csv.isBlank()) {
            return List.of();
        }
        List<String> result = new ArrayList<>();
        for (String part : csv.split(",")) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                result.add(trimmed);
            }
        }
        return result;
    }
}