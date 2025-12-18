package com.fitness.activityService.service;

import com.fitness.activityService.dto.ActivityRequest;
import com.fitness.activityService.dto.ActivityResponse;
import com.fitness.activityService.mapper.ActivityMapper;
import com.fitness.activityService.model.Activity;
import com.fitness.activityService.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserValidationService userValidationService;

    public ActivityResponse trackActivity(ActivityRequest request) {
        boolean isValidUser = Boolean.TRUE.equals(userValidationService.validateUser(request.userId()).block());
        if (!isValidUser) {
            throw new RuntimeException("invalid user" + request.userId());
        }

        Activity activity = ActivityMapper.INSTANCE.toEntity(request);
        return ActivityMapper.INSTANCE.toDto(activityRepository.save(activity));

    }

    public List<ActivityResponse> getUserActivity(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId);
        return ActivityMapper.INSTANCE.toDto(activities);
    }


    public ActivityResponse getActivities(String activityId) {
        Activity activities = activityRepository.findById(activityId).orElseThrow(() -> new RuntimeException("no activity on this id"));
        return ActivityMapper.INSTANCE.toDto(activities);
    }


}
