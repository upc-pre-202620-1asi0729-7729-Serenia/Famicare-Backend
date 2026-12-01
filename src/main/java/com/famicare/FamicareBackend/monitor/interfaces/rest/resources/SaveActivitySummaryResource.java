package com.famicare.FamicareBackend.monitor.interfaces.rest.resources;

public record SaveActivitySummaryResource(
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
) {}