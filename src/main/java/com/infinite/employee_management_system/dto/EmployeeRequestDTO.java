package com.infinite.employee_management_system.dto;

import com.infinite.employee_management_system.entity.EmployeeTeam;
import com.infinite.employee_management_system.entity.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor@NoArgsConstructor
@Schema(description = "Employee object containing all required details")
public class EmployeeRequestDTO {

    @NotBlank(message = "Employee name is required.")
    @Schema(description = "Employee Name")
    private String employeeName;
    @NotBlank(message = "Employee Email is required.")
    @Schema(description = "Employee Email")
    @Email(message = "Email Should be valid")
    private String employeeEmail;
    @NotBlank(message = "Employee Phone Number is required.")

    @Pattern(
            regexp = "^\\+?[0-9]{10,15}$",
            message = "Phone number must be valid with country code (e.g., +919876543210)"
    )
    @Schema(description = "Employee Phone Number")
    private String employeePhoneNumber;
    @NotBlank(message = "Employee office location is required.")
    @Schema(description = "Employee Office Location")
    private String employeeOfficeLocation;
    @NotNull(message = "Employee team is requires.")
    @Schema(description = "Employee Team")
    private EmployeeTeam employeeTeam;
    @NotBlank(message = "Employee password is required")
    private String employeePassword;
    @NotNull(message = "Role is required")
    private Role role;
}
