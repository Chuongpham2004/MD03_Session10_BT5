package org.example.md03_session10_bt5.services;

import lombok.RequiredArgsConstructor;
import org.example.md03_session10_bt5.dtos.req.PatientRequest;
import org.example.md03_session10_bt5.exceptions.ResourceNotFoundException;
import org.example.md03_session10_bt5.models.Patient;
import org.example.md03_session10_bt5.repositories.IPatientRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final IPatientRepository patientRepository;

    public Patient findPatientById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient with id " + id + " not found"));
    }

    public Patient createPatient(PatientRequest request) {
        Patient patient = Patient.builder()
                .fullName(request.getFullName())
                .dateOfBirth(request.getDateOfBirth())
                .gender(request.getGender())
                .phoneNumber(request.getPhoneNumber())
                .address(request.getAddress())
                .build();
        return patientRepository.save(patient);
    }
}
