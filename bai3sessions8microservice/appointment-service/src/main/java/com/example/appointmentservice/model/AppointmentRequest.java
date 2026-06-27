package com.example.appointmentservice.model;

public class AppointmentRequest {
    private String patientName;
    private String patientId;  // Thêm patientId
    private String doctorId;
    private String reason;
    private String appointmentDate;
    private String timeSlot;

    // Constructor mặc định
    public AppointmentRequest() {
    }

    // Constructor đầy đủ
    public AppointmentRequest(String patientName, String patientId, String doctorId,
                              String reason, String appointmentDate, String timeSlot) {
        this.patientName = patientName;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.reason = reason;
        this.appointmentDate = appointmentDate;
        this.timeSlot = timeSlot;
    }

    // Getters và Setters
    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    @Override
    public String toString() {
        return "AppointmentRequest{" +
                "patientName='" + patientName + '\'' +
                ", patientId='" + patientId + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", reason='" + reason + '\'' +
                ", appointmentDate='" + appointmentDate + '\'' +
                ", timeSlot='" + timeSlot + '\'' +
                '}';
    }
}