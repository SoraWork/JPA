package com.phongservice.jpa.entity;

//import jakarta.persistence.*;
//import lombok.*;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "student_subject_result")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class StudentSubjectResult {
//
//    @EmbeddedId
//    private StudentSubjectKey id;
//
//    @ManyToOne
//    @MapsId("studentId") // ánh xạ studentId từ khóa chính
//    @JoinColumn(name = "student_id")
//    private Student student;
//
//    @ManyToOne
//    @MapsId("subjectId") // ánh xạ subjectId từ khóa chính
//    @JoinColumn(name = "subject_id")
//    private Subject subject;
//
//    @Column(name = "final_score")
//    private Double finalScore;
//
//}

import jakarta.persistence.*;

@IdClass(StudentSubjectId.class)
@Entity
public class StudentSubjectResult {

    @Id
    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @Id
    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    private Double finalScore;
}