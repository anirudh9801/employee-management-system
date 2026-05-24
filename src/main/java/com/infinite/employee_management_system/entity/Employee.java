package com.infinite.employee_management_system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "employees")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @Column(nullable = false)
    private String employeeName;

    @Column(nullable = false)
    private String employeePhoneNumber;

    @Column(nullable = false, unique = true)
    private String employeeEmail;

    @Column(nullable = false)
    private String employeeOfficeLocation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmployeeTeam employeeTeam;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmployeeStatus employeeStatus;

    @Column(nullable = false)
    private String employeePassword;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

}
