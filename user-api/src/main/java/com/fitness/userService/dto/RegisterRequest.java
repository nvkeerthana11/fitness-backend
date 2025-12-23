package com.fitness.userService.dto;

import com.fitness.userService.enums.MedicalConstraint;
import jakarta.validation.constraints.*;

public record RegisterRequest(

        @NotBlank
        @Email
        String email,

        @NotBlank
        String password,

        @NotBlank
        String firstName,

        @NotBlank
        String lastName,

        @NotNull
        @Min(13)
        @Max(100)
        Integer age,

        @NotBlank
        String gender,

        @NotNull
        @DecimalMin("30.0")
        Double weightKg,

        @NotNull
        @DecimalMin("100.0")
        Double heightCm,

        @NotBlank
        String fitnessGoal,

        @NotBlank
        String experienceLevel,

        @NotNull
        MedicalConstraint medicalConstraint
) {
}
