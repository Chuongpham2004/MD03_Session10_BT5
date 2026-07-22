package org.example.md03_session10_bt5.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
@Slf4j
public class TestController {
    @GetMapping("/test-error")
    public ResponseEntity<String> testSystemError() {
        log.info("Bat dau goi API test loi...");

        int result = 100 / 0;
        return ResponseEntity.ok("Ket qua: " + result);
    }
}
