package com.example.srms.Service;

import com.example.srms.Model.UserModel;
import com.example.srms.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get email by roll number
    public String getEmailByRollNo(String rollNo) {
        UserModel student = userRepository.findByRollNo(rollNo);
        return student != null ? student.getEmail() : null;
    }

    // Get student by roll number
    public UserModel getStudentByRollNo(String rollNo) {
        return userRepository.findByRollNo(rollNo);
    }

    // Get all students
    public List<UserModel> getAllStudents() {
        return userRepository.findAll();
    }

    // Save or update student
    public UserModel saveStudent(UserModel student) {
        return userRepository.save(student);
    }
}
