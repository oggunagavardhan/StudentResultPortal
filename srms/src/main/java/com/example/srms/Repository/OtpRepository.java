package com.example.srms.Repository;

import com.example.srms.Model.OtpModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpModel, Long> {
    Optional<OtpModel> findTopByRollNoOrderByCreatedAtDesc(String rollNo);
    void deleteByRollNo(String rollNo);
}
