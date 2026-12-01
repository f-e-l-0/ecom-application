package com.jkuat.userservice.user.dto;

import com.jkuat.userservice.user.entity.User;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter

public class UserCreateRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name must not exceed the listed characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name must not exceed 50 characters")
    private String lastName;


    @Pattern(
            regexp = "^\\+254[71]\\d{8}$",
            message = "Phone number must be a valid Kenyan number starting with +2547 or +2541"
    )/// hapa lazima ukuwe mkenya bois
    private String phoneNumber;

    @Past(message = "Date of birth must be in the past")
    /// the @Past annotation says that the date must be  from the past
    private LocalDate dateOfBirth;

    @NotNull(message = "Gender is required")
    private User.Gender gender;
}
/**
 * Request DTO for creating a new user.
 *
 * <p>Example JSON payload:</p>
 * <pre>{@code
 * {
 *   "username": "felix_mzee",
 *   "email": "felix@jaduong.com",
 *   "firstName": "Felix",
 *   "lastName": "babu",
 *   "phoneNumber": "+254712345678",
 *   "dateOfBirth": "2002-05-14",
 *   "gender": "MALE"
 * }
 * }</pre>
 */