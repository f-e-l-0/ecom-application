package com.jkuat.userservice.user.dto;

import com.jkuat.userservice.user.entity.User;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UserUpdateRequest {

    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 character")
    private String userName;

    @Email(message = " email should be valid")
    private String email;

    @Size(max = 50, message = "First name must not exceed 50 characters")
    private String firstName;

    @Size(max = 50, message = "Last name must not exceed 50 characters")
    private String lastName;

    @Pattern(
            regexp = "^\\+254[71]\\d{8}$",
            message = "Phone number must be a valid Kenyan number starting with +2547 or +2541"
    )
    @NotBlank(message = "the phone number cannot be blank")
    private String phoneNumber;


    @Past(message = "Date of birth must be in the past")
    private LocalDate birthDate;

    private User.Gender gender;

    private String profilePictureUrl;
}
