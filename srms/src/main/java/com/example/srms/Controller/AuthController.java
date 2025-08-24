package com.example.srms.Controller;

import com.example.srms.Service.OtpService;
import com.example.srms.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private OtpService otpService;

    // 🔹 Send OTP to email
    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String rollNo, Model model) {
        String email = userService.getEmailByRollNo(rollNo); // use email instead of phone
        if (email == null) {
            model.addAttribute("error", "Invalid Roll No!");
            model.addAttribute("otpSent", false); // ensure OTP form hidden
            return "index";
        }

        // Send OTP
        otpService.sendOtp(rollNo, email);

        // Keep rollNo filled in form
        model.addAttribute("rollNo", rollNo);
        model.addAttribute("otpSent", true); // show OTP input
        return "index"; // reload same page
    }

    // 🔹 Verify OTP
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String rollNo,
                            @RequestParam String otp,
                            Model model) {
        boolean valid = otpService.validateOtp(rollNo, otp);

        if (valid) {
            model.addAttribute("student", userService.getStudentByRollNo(rollNo));
            return "home"; // redirect to dashboard/home
        } else {
            model.addAttribute("error", "Invalid OTP!");
            model.addAttribute("rollNo", rollNo);
            model.addAttribute("otpSent", true); // keep OTP field visible
            return "index"; // stay on same page
        }
    }
}
