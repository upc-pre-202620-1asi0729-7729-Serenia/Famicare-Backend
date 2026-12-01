package com.famicare.FamicareBackend.monitor.domain.model.aggregates;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "activity_summaries")
@Getter
@NoArgsConstructor
public class ActivitySummary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long elderlyProfileId;

    private Integer averageDailySteps;
    private Integer monPercent;
    private Integer tuePercent;
    private Integer wedPercent;
    private Integer thuPercent;
    private Integer friPercent;
    private Integer satPercent;
    private Integer sunPercent;

    private Integer activeTimeMinutes;
    private String activeTimeTrend;
    private Integer estimatedRestMinutes;
    private String restStatus;
    private Integer weeklyOutings;
    private Integer unusualInactivityEvents;

    public ActivitySummary(Long elderlyProfileId) {
        this.elderlyProfileId = elderlyProfileId;
    }

    public void updateMetrics(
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
        this.averageDailySteps = averageDailySteps;
        this.monPercent = monPercent;
        this.tuePercent = tuePercent;
        this.wedPercent = wedPercent;
        this.thuPercent = thuPercent;
        this.friPercent = friPercent;
        this.satPercent = satPercent;
        this.sunPercent = sunPercent;
        this.activeTimeMinutes = activeTimeMinutes;
        this.activeTimeTrend = activeTimeTrend;
        this.estimatedRestMinutes = estimatedRestMinutes;
        this.restStatus = restStatus;
        this.weeklyOutings = weeklyOutings;
        this.unusualInactivityEvents = unusualInactivityEvents;
    }
}