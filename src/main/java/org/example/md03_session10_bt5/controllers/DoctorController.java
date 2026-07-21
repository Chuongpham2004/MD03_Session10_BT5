package org.example.md03_session10_bt5.controllers;

import lombok.RequiredArgsConstructor;
import org.example.md03_session10_bt5.models.Doctor;
import org.example.md03_session10_bt5.services.DoctorService;
import org.example.md03_session10_bt5.wrapper.ApiResponse;
import org.example.md03_session10_bt5.wrapper.Meta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;
    @GetMapping
    public ResponseEntity<ApiResponse<List<Doctor>>> getAllDoctors(

            @PageableDefault(page = 0, size = 10) Pageable pageable) {

        // 1. Lấy Page<Doctor> thật từ Database
        Page<Doctor> doctorPage = doctorService.getAllDoctors(pageable);

        Meta meta = new Meta(
                doctorPage.getNumber() + 1,
                doctorPage.getSize(),
                doctorPage.getTotalElements(),
                doctorPage.getTotalPages()
        );


        List<Doctor> doctorsList = doctorPage.getContent();


        ApiResponse<List<Doctor>> response = new ApiResponse<>("success", 200, doctorsList, meta);

        return ResponseEntity.ok(response);
    }
}
