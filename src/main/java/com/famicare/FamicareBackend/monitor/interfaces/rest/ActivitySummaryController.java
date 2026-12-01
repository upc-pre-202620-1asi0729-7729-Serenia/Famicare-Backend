package com.famicare.FamicareBackend.monitor.interfaces.rest;

import com.famicare.FamicareBackend.monitor.domain.model.aggregates.ActivitySummary;
import com.famicare.FamicareBackend.monitor.infrastructure.persistence.jpa.ActivitySummaryRepository;
import com.famicare.FamicareBackend.monitor.interfaces.rest.resources.ActivitySummaryResource;
import com.famicare.FamicareBackend.monitor.interfaces.rest.resources.SaveActivitySummaryResource;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/activity-summaries")
@Tag(name = "Activity Summaries", description = "Weekly mobility and routine summaries")
public class ActivitySummaryController {

    private final ActivitySummaryRepository repository;

    public ActivitySummaryController(ActivitySummaryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<ActivitySummaryResource> getByElderlyProfileId(
            @RequestParam Long elderlyProfileId
    ) {
        return repository.findByElderlyProfileId(elderlyProfileId)
                .map(ActivitySummaryResource::fromEntity)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ActivitySummaryResource> saveOrUpdate(
            @RequestBody SaveActivitySummaryResource resource
    ) {
        ActivitySummary summary = repository.findByElderlyProfileId(resource.elderlyProfileId())
                .orElseGet(() -> new ActivitySummary(resource.elderlyProfileId()));

        summary.updateMetrics(
                resource.averageDailySteps(),
                resource.monPercent(),
                resource.tuePercent(),
                resource.wedPercent(),
                resource.thuPercent(),
                resource.friPercent(),
                resource.satPercent(),
                resource.sunPercent(),
                resource.activeTimeMinutes(),
                resource.activeTimeTrend(),
                resource.estimatedRestMinutes(),
                resource.restStatus(),
                resource.weeklyOutings(),
                resource.unusualInactivityEvents()
        );

        ActivitySummary saved = repository.save(summary);
        return ResponseEntity.ok(ActivitySummaryResource.fromEntity(saved));
    }
}