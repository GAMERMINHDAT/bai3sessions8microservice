package com.example.appointmentservice.controller;

import com.example.appointmentservice.dto.ApiResponseError;
import com.example.appointmentservice.dto.AppointmentResponse;
import com.example.appointmentservice.model.AppointmentRequest;
import com.example.appointmentservice.service.AppointmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    private static final Logger log = LoggerFactory.getLogger(AppointmentController.class);

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<?> bookAppointment(@RequestBody AppointmentRequest request) {
        log.info("Received appointment booking request: {}", request);

        try {
            Object result = appointmentService.addAppointment(request);

            if (result instanceof AppointmentResponse) {
                return ResponseEntity.ok(result);
            }

            if (result instanceof ApiResponseError) {
                ApiResponseError error = (ApiResponseError) result;
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
            }

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            log.error("Unexpected error: {}", e.getMessage(), e);

            ApiResponseError error = new ApiResponseError(
                    "An unexpected error occurred",
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Internal Server Error"
            );
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}