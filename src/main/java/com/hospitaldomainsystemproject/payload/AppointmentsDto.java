package com.hospitaldomainsystemproject.payload;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
public class AppointmentsDto {

    private int id;

    @NotNull(message = "Patient ID required")
    @Positive(message = "Patient ID must be positive")
    private Integer patient_id;

    @NotNull(message = "Doctor ID required")
    @Positive(message = "Doctor ID must be positive")
    private Integer doctor_id;

    @NotNull(message = "Date required")
    @FutureOrPresent(message = "Appointment date must be today or future")
    private Date date;

    @NotNull(message = "Status required")
    private String status; // or use Enum
}