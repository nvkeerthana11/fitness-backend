package com.fitness.userService.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(@NotBlank(message = "Email is required") @Email String email,
                              @NotBlank(message = "password is required") @Size(min=6,message="Password should be minimum of 6 characters") String password,
                              String firstName,
                              String lastName){
}
