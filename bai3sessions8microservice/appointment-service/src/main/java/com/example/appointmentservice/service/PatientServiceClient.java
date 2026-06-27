package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.PatientResponse;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PatientServiceClient {

    private static final Logger log = LoggerFactory.getLogger(PatientServiceClient.class);

    @Autowired
    private RestTemplate restTemplate;

    @Value("${patient.service.url}")
    private String patientServiceUrl;

    private static final String PATIENT_RETRY = "patientRetry";

    /**
     * Gọi Patient Service với Retry
     * Sẽ thử lại tối đa 3 lần nếu gặp ResourceAccessException
     */
    @Retry(name = PATIENT_RETRY, fallbackMethod = "getPatientInfoFallback")
    public PatientResponse getPatientInfo(String patientId) {
        log.info("Calling Patient Service for ID: {} (Attempt: {})",
                patientId, getCurrentAttempt());

        try {
            String url = patientServiceUrl + "/patients/" + patientId;
            PatientResponse patient = restTemplate.getForObject(url, PatientResponse.class);
            log.info("Successfully retrieved patient: {}", patient);
            return patient;
        } catch (Exception e) {
            log.error("Error calling Patient Service: {}", e.getMessage());
            throw e;
        }
    }

    /**
     * Fallback method khi Retry thất bại
     */
    public PatientResponse getPatientInfoFallback(String patientId, Exception e) {
        log.error("Retry failed after 3 attempts for patient ID: {}. Error: {}",
                patientId, e.getMessage());

        // Trả về patient thông tin mặc định
        return new PatientResponse(
                "UNKNOWN",
                "Patient Unavailable",
                "N/A",
                "N/A"
        );
    }

    /**
     * Helper method để lấy số lần thử hiện tại (từ MDC hoặc ThreadLocal)
     * Có thể dùng để debug
     */
    private int getCurrentAttempt() {
        // Có thể implement logic để lấy số lần retry hiện tại
        // Đơn giản là trả về 0, vì Resilience4j sẽ tự log
        return 0;
    }
}