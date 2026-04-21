package com.hospitaldomainsystemproject.payload;

import com.hospitaldomainsystemproject.model.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserDto {

    private int id;
    @NotBlank(message= "name is required")
    private String name;
    @NotBlank(message= "email is required")
    private String email;
    @NotBlank(message= "password is required")
    private String password;

    @NotBlank(message= "role is required")
    private Role role;

}
