package com.hackathon.placementtrackerapi.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OverviewDTO {
    private String studentName;
    private long totalOpportunities;
    private int targetRoleMatchPercentage;
    private long applicationsCount;
}