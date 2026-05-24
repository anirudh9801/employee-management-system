package com.infinite.employee_management_system.dto;

import com.infinite.employee_management_system.entity.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeStatusUpdateDTO {

    private EmployeeStatus employeeStatus;
}
