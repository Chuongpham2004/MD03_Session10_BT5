package org.example.md03_session10_bt5.services;

import lombok.RequiredArgsConstructor;
import org.example.md03_session10_bt5.models.Doctor;
import org.example.md03_session10_bt5.repositories.IDoctorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final IDoctorRepository doctorRepository;

    public Page<Doctor> getAllDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable);
    }
}
