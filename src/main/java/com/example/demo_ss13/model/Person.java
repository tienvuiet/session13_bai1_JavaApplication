package com.example.demo_ss13.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "persons")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Person {
    // khai bao khoa chinh
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name")
    private String fullName;

//    @Column(name = "age")
//    // neu khong dat ten cot tu dong se lay ten bien la ten cot
    private Integer age;

}
