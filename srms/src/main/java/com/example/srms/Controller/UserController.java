package com.example.srms.Controller;

import com.example.srms.Service.OtpService;
import com.example.srms.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private OtpService otpService;

    @GetMapping("/")
    public String showLoginPage(Model model) {
        model.addAttribute("otpSent", false);
        return "index";
    }

    @PostMapping("/sendOtp")
    public String sendOtp(@RequestParam String rollNo, Model model) {
        String email = userService.getEmailByRollNo(rollNo);
        if (email == null) {
            model.addAttribute("error", "Invalid Roll No!");
            model.addAttribute("otpSent", false);
            return "index";
        }
        otpService.sendOtp(rollNo, email);
        model.addAttribute("rollNo", rollNo);
        model.addAttribute("otpSent", true);
        return "index";
    }

    @PostMapping("/verifyOtp")
    public String verifyOtp(@RequestParam String rollNo,
                            @RequestParam String otp,
                            Model model) {
        boolean valid = otpService.validateOtp(rollNo, otp);
        if (valid) {
            model.addAttribute("student", userService.getStudentByRollNo(rollNo));
            return "home";
        } else {
            model.addAttribute("rollNo", rollNo);
            model.addAttribute("otpSent", true);
            model.addAttribute("error", "Invalid OTP!");
            return "index";
        }
    }
}
