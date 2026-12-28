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

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;


    public ActivityResponse trackActivity(ActivityRequest activityRequest) {
        System.out.println("Type: " + activityRequest.getType());
        System.out.println("Duration: " + activityRequest.getDuration());
        System.out.println("Calories: " + activityRequest.getCaloriesBurned());
        System.out.println("Start Time: " + activityRequest.getStartTime());
        System.out.println("Metrics: " + activityRequest.getAdditionalMetrics());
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
        System.out.println("Saved Type: " + savedActivity.getType());
        System.out.println("Saved Duration: " + savedActivity.getDuration());
        System.out.println("Saved Calories: " + savedActivity.getCaloriesBurned());
      return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity activity) {

        ActivityResponse response = new ActivityResponse();

        response.setId(activity.getId());
        response.setUserId(activity.getUser().getId());
        response.setType(activity.getType());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());

        return response;
    }

    public List<ActivityResponse> getUserActivity(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId);

        return activities.stream().map(this::mapToResponse).collect(Collectors.toList());
    }
}
