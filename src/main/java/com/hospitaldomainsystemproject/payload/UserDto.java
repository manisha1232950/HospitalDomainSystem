package com.hospitaldomainsystemproject.payload;

import com.hospitaldomainsystemproject.model.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private int id;
    @NotBlank
    @Size(min = 2, max = 50)
    private String name;

    @NotBlank(message= "email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message= "password is required")
    /*@Size(min = 6, message = "Password must be at least 6 characters")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).*$",
            message = "Password must contain uppercase, lowercase, number, special character")*/

    private String password;

    private Long contactNumber;

    @NotNull(message= "role is required")
    private Role role;

}
