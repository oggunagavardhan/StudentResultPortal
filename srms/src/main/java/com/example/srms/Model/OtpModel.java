package com.example.srms.Model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "otps")
public class OtpModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rollNo;
    private String otp;
    private LocalDateTime createdAt;

    public OtpModel() {}

    public OtpModel(String rollNo, String otp, LocalDateTime createdAt) {
        this.rollNo = rollNo;
        this.otp = otp;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getOtp() { return otp; }
    public void setOtp(String otp) { this.otp = otp; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
