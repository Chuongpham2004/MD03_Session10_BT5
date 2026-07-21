package org.example.md03_session10_bt5.services;

import lombok.RequiredArgsConstructor;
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
}
