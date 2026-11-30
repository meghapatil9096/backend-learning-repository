package com.example.springboot.employee;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
public class UserEntity {
    @Id
    private Long id;

    @Column
    private  String name;

    @Column
    private String email;

    @Column
    private String mobile;

    @Column
    private  int age;


}

