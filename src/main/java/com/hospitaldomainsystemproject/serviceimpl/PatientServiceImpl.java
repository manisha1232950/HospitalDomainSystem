package com.hospitaldomainsystemproject.serviceimpl;

import com.hospitaldomainsystemproject.payload.PatientDto;
import com.hospitaldomainsystemproject.service.PatientService;

import java.util.List;

public class PatientServiceImpl implements PatientService {


    @Override
    public PatientDto createPatient(PatientDto patient) {
        return null;
    }

    @Override
    public PatientDto updatePatient(PatientDto patient, Integer patientId) {
        return null;
    }

    @Override
    public PatientDto getPatientById(Integer patientId) {
        return null;
    }

    @Override
    public List<PatientDto> getAllPatients() {
        return List.of();
    }

    @Override
    public void deletePatient(Integer patientId) {

    }
}
