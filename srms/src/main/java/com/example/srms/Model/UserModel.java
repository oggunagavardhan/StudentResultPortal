package com.example.srms.Model;

import javax.persistence.*;
import lombok.Data;
import java.sql.Date;

@Entity
@Table(name = "results")
@Data   // Lombok auto-generates getters, setters, toString, equals, hashCode
public class UserModel {

    @Id
    @Column(name = "roll_no", nullable = false, unique = true)
    private String rollNo;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "father_name", nullable = false, length = 100)
    private String fatherName;

    @Column(name = "dob")
    private Date dob;

    @Column(name = "telugu")
    private int telugu;

    @Column(name = "hindi")
    private int hindi;

    @Column(name = "english")
    private int english;

    @Column(name = "maths")
    private int maths;

    @Column(name = "science")
    private int science;

    @Column(name = "social")
    private int social;

    @Column(name = "total")
    private int total;

    @Column(name = "percentage", precision = 5, scale = 2)
    private double percentage;

    @Column(name = "grade", length = 5)
    private String grade;

    @Column(name = "status", length = 10)
    private String status;
    private String email;
}
