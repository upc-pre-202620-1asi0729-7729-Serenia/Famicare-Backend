package com.famicare.FamicareBackend.monitor.interfaces.rest.resources;

import com.famicare.FamicareBackend.monitor.domain.model.aggregates.ActivitySummary;

public record ActivitySummaryResource(
        Long id,
        Long elderlyProfileId,
        Integer averageDailySteps,
        Integer monPercent,
        Integer tuePercent,
        Integer wedPercent,
        Integer thuPercent,
        Integer friPercent,
        Integer satPercent,
        Integer sunPercent,
        Integer activeTimeMinutes,
        String activeTimeTrend,
        Integer estimatedRestMinutes,
        String restStatus,
        Integer weeklyOutings,
        Integer unusualInactivityEvents
) {
    public static ActivitySummaryResource fromEntity(ActivitySummary entity) {
        return new ActivitySummaryResource(
                entity.getId(),
                entity.getElderlyProfileId(),
                entity.getAverageDailySteps(),
                entity.getMonPercent(),
                entity.getTuePercent(),
                entity.getWedPercent(),
                entity.getThuPercent(),
                entity.getFriPercent(),
                entity.getSatPercent(),
                entity.getSunPercent(),
                entity.getActiveTimeMinutes(),
                entity.getActiveTimeTrend(),
                entity.getEstimatedRestMinutes(),
                entity.getRestStatus(),
                entity.getWeeklyOutings(),
                entity.getUnusualInactivityEvents()
        );
    }
}