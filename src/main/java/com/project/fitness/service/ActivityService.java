package com.project.fitness.service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;


    public ActivityResponse trackActivity(ActivityRequest activityRequest) {
        User user = userRepository.findById(activityRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("Invaild user:" + activityRequest.getUserId()));
        Activity activity = Activity.builder()
                .user(user)
                .type(activityRequest.getType())
                .caloriesBurned(activityRequest.getCaloriesBurned())
                .additionalMetrics(activityRequest.getAdditionalMetrics())
                .startTime(activityRequest.getStartTime())
                .createdAt(activityRequest.getStartTime())
                .duration(activityRequest.getDuration()).build();
      Activity savedActivity =   activityRepository.save(activity);
      return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity savedActivity) {
        ActivityResponse activityResponse = new ActivityResponse();
        activityResponse.setId(activityResponse.getId());
        activityResponse.setUserId(activityResponse.getId());
        activityResponse.setType(activityResponse.getType());
        activityResponse.setDuration(activityResponse.getDuration());
        activityResponse.setCaloriesBurned(activityResponse.getCaloriesBurned());
        activityResponse.setStartTime(activityResponse.getStartTime());
        activityResponse.setCreatedAt(activityResponse.getCreatedAt());
        activityResponse.setAdditionalMetrics(activityResponse.getAdditionalMetrics());
        activityResponse.setUpdatedAt(activityResponse.getUpdatedAt());
        return activityResponse;
    }
}
