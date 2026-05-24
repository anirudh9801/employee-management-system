package com.infinite.employee_management_system.dto;

import com.infinite.employee_management_system.entity.EmployeeStatus;
import com.infinite.employee_management_system.entity.EmployeeTeam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Response object for employe")
public class EmployeeResponseDTO {
    @Schema(description = "Employee Id")
    private Long employeeId;
    @Schema(description = "Employee Name")
    private String employeeName;
    @Schema(description = "Employee Email")
    private String employeeEmail;
    @Schema(description = "Employee Team")
    private EmployeeTeam employeeTeam;
    @Schema(description = "Employee Status")
    private EmployeeStatus employeeStatus;
}
