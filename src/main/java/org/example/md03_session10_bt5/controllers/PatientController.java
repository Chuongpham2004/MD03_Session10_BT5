package org.example.md03_session10_bt5.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.md03_session10_bt5.dtos.req.PatientRequest;
import org.example.md03_session10_bt5.models.Patient;
import org.example.md03_session10_bt5.services.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Period;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {
    private final PatientService patientService;

    @GetMapping("/{id}")
    public ResponseEntity<Patient> findPatientById(@PathVariable Long id) {
        Patient patient = patientService.findPatientById(id);
        return ResponseEntity.ok(patient);
    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(@RequestBody PatientRequest request) {
        log.info("Tiếp nhận bệnh nhân mới :{}", request.getFullName());
        int currentAge = Period.between(request.getDateOfBirth(), java.time.LocalDate.now()).getYears();
        if (currentAge > 120) {
            log.warn("Cảnh báo: Bệnh nhân {} có số tuổi quá cao ({} tuổi). Cần kiểm tra lại tính hợp lệ của dữ liệu!",
                    request.getFullName(), currentAge);
            ;
        }
        Patient patient = patientService.createPatient(request);
        return ResponseEntity.ok(patient);
    }
}
