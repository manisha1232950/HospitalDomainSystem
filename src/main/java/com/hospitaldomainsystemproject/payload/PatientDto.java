package com.hospitaldomainsystemproject.payload;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PatientDto {

    private int id;

    @NotBlank(message= "name is required")
    private String name;
    @NotBlank(message= "age is required")
    private int age;
    @NotBlank(message= "gender is required")
    private String gender;

    private String address;

    @NotBlank(message= "phone is required")
    private String phone;

}
