package com.example.patientservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private static final Logger log = LoggerFactory.getLogger(PatientController.class);

    // Giả lập database patient
    private static final Map<String, Map<String, Object>> patientDatabase = new HashMap<>();

    static {
        // Dữ liệu mẫu
        Map<String, Object> patient1 = new HashMap<>();
        patient1.put("id", "P001");
        patient1.put("name", "Nguyễn Văn A");
        patient1.put("phone", "0901234567");
        patient1.put("email", "nguyenvana@email.com");
        patientDatabase.put("P001", patient1);

        Map<String, Object> patient2 = new HashMap<>();
        patient2.put("id", "P002");
        patient2.put("name", "Trần Thị B");
        patient2.put("phone", "0901234568");
        patient2.put("email", "tranthib@email.com");
        patientDatabase.put("P002", patient2);
    }

    @GetMapping("/{patientId}")
    public Map<String, Object> getPatientInfo(@PathVariable String patientId) {
        log.info("Getting patient info for ID: {}", patientId);

        // Giả lập delay để test retry
        simulateDelay();

        Map<String, Object> patient = patientDatabase.get(patientId);
        if (patient == null) {
            log.warn("Patient not found: {}", patientId);
            throw new RuntimeException("Patient not found");
        }

        return patient;
    }

    // Method giả lập delay để test Retry
    private void simulateDelay() {
        // Random delay từ 0-5 giây
        try {
            int delay = (int) (Math.random() * 5000);
            log.info("Simulating delay: {}ms", delay);
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}