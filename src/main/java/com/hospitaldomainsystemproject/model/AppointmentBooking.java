package com.hospitaldomainsystemproject.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Table(name="appointment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /*@ManyToOne
    @JoinColumn(name="patient_id")*/
    private int patient_id;

   /* @ManyToOne
    @JoinColumn(name = "doctor_id")*/
    private int doctor_id;
    private LocalDate date;
    private String status;  // BOOKED, CANCELLED
}
