package com.hospitaldomainsystemproject.service;

import com.hospitaldomainsystemproject.payload.PatientDto;

import java.util.List;

public interface PatientService {

    PatientDto createPatient(PatientDto patient);

    PatientDto updatePatient(PatientDto patient, Integer patientId);

    PatientDto getPatientById(Integer patientId);

    List<PatientDto> getAllPatients();

    void deletePatient(Integer patientId);
}
/*APIs:
Create Patient
Update Patient
Get Patient by ID
Get All Patients
Delete Patient
*/

