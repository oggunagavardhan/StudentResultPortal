package com.example.srms.Repository;

import com.example.srms.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel, String> {
    UserModel findByRollNo(String rollNo);
}
