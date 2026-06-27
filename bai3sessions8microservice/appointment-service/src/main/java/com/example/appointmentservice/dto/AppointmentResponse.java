package com.example.appointmentservice.dto;

public class AppointmentResponse {
    private String message;
    private String appointmentId;
    private String patientName;
    private String doctorId;
    private String appointmentDate;
    private String status;

    // Constructor mặc định
    public AppointmentResponse() {
    }

    // Constructor đầy đủ
    public AppointmentResponse(String message, String appointmentId, String patientName,
                               String doctorId, String appointmentDate, String status) {
        this.message = message;
        this.appointmentId = appointmentId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.status = status;
    }

    // Getters
    public String getMessage() {
        return message;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setMessage(String message) {
        this.message = message;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}