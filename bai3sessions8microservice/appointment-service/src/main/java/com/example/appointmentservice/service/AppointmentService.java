package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.ApiResponseError;
import com.example.appointmentservice.dto.AppointmentResponse;
import com.example.appointmentservice.dto.PatientResponse;
import com.example.appointmentservice.model.AppointmentRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Service
public class AppointmentService {

    private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private PatientServiceClient patientServiceClient;

    private static final String DOCTOR_SERVICE_CB = "doctorServiceCB";

    /**
     * Đặt lịch hẹn - Kết hợp Circuit Breaker + Retry
     * 1. Gọi Patient Service để lấy thông tin bệnh nhân (có Retry)
     * 2. Gọi Doctor Service để kiểm tra lịch (có Circuit Breaker)
     */
    @CircuitBreaker(name = DOCTOR_SERVICE_CB, fallbackMethod = "fallbackAddAppointment")
    public Object addAppointment(AppointmentRequest request) {
        log.info("Processing appointment for patient: {}", request.getPatientName());

        // Bước 1: Lấy thông tin bệnh nhân (có Retry)
        PatientResponse patient = patientServiceClient.getPatientInfo(request.getPatientId());
        log.info("Retrieved patient info: {}", patient);

        // Bước 2: Kiểm tra bác sĩ có available không
        String url = "http://localhost:8082/doctors/" + request.getDoctorId() + "/availability";
        Boolean isAvailable = restTemplate.getForObject(url, Boolean.class);

        if (Boolean.TRUE.equals(isAvailable)) {
            // Tạo appointment thành công
            String appointmentId = UUID.randomUUID().toString();
            AppointmentResponse response = new AppointmentResponse(
                    "Appointment booked successfully",
                    appointmentId,
                    patient.getName(),
                    request.getDoctorId(),
                    request.getAppointmentDate(),
                    "CONFIRMED"
            );
            log.info("Appointment created: {}", response);
            return response;
        } else {
            log.warn("Doctor {} is not available", request.getDoctorId());
            return new AppointmentResponse(
                    "Doctor is not available at the selected time",
                    null,
                    patient.getName(),
                    request.getDoctorId(),
                    request.getAppointmentDate(),
                    "REJECTED"
            );
        }
    }

    /**
     * Fallback method khi Circuit Breaker OPEN
     */
    public ApiResponseError fallbackAddAppointment(AppointmentRequest request, Exception e) {
        log.error("Circuit Breaker OPEN! Doctor service is unavailable. Error: {}", e.getMessage());

        return new ApiResponseError(
                "Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây",
                HttpStatus.SERVICE_UNAVAILABLE.value(),
                "Doctor Service Error"
        );
    }
}