package com.example.srms.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private JavaMailSender mailSender;

    private Map<String, String> otpStore = new HashMap<>();
    private final int EXPIRY_MINUTES = 5; // OTP validity

    // Send OTP to email
    public void sendOtp(String rollNo, String email) {
        String otp = generateOtp();
        otpStore.put(rollNo, otp);

        // Calculate expiry time
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(EXPIRY_MINUTES);
        String formattedExpiry = expiryTime.format(DateTimeFormatter.ofPattern("hh:mm a"));

        String subject = "Your OTP - oggu nagavardhan";
        String body = buildEmailTemplate(otp, formattedExpiry);

        sendEmail(email, subject, body);
    }

    // Validate OTP
    public boolean validateOtp(String rollNo, String otp) {
        return otp.equals(otpStore.get(rollNo));
    }

    private String generateOtp() {
        Random random = new Random();
        int number = 1000 + random.nextInt(9000);
        return String.valueOf(number);
    }

    // ✅ User-friendly email template
    private String buildEmailTemplate(String otp, String expiryTime) {
        return "<div style='font-family:Arial,sans-serif;max-width:450px;margin:20px auto;"
                + "padding:25px;border:1px solid #ddd;border-radius:10px;background:#ffffff;"
                + "box-shadow:0 4px 10px rgba(0,0,0,0.1);'>"

                + "<h2 style='color:#2b7a78;text-align:center;margin-bottom:20px;'>oggu nagavardhan</h2>"

                + "<p style='font-size:16px;margin:10px 0;'>Dear User,</p>"

                + "<p style='font-size:16px;margin:10px 0;'>Your One-Time Password (OTP) is:</p>"

                + "<div style='text-align:center;margin:20px 0;'>"
                + "<span style='display:inline-block;font-size:28px;font-weight:bold;"
                + "color:#333;padding:12px 24px;border:2px dashed #2b7a78;"
                + "border-radius:8px;background:#f1fdfc;'>" + otp + "</span>"
                + "</div>"

                + "<p style='font-size:14px;margin:15px 0;color:#555;'>"
                + "⏰ This OTP will expire at <b>" + expiryTime + "</b> (valid for " + EXPIRY_MINUTES + " minutes)."
                + "</p>"

                + "<p style='color:#d9534f;font-weight:bold;margin:15px 0;'>"
                + "⚠ Do not share this OTP with anyone."
                + "</p>"

                + "<p style='font-size:14px;margin-top:25px;color:#888;text-align:right;'>"
                + "Regards,<br/><b>oggu nagavardhan</b>"
                + "</p>"

                + "</div>";
    }

    private void sendEmail(String to, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true); // true = HTML
            mailSender.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
