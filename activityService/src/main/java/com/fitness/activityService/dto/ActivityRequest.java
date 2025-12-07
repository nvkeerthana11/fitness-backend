package com.fitness.activityService.dto;

import com.fitness.activityService.model.ActivityType;

import java.time.LocalDateTime;
import java.util.Map;

public record ActivityRequest(String userId, ActivityType type, Integer duration, Integer caloriesBurned,
                              Map<String, Object> additionalMetrics, LocalDateTime startTime) {
}
