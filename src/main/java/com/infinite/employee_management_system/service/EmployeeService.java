package com.infinite.employee_management_system.service;

import com.infinite.employee_management_system.entity.Employee;
import com.infinite.employee_management_system.entity.EmployeeStatus;
import com.infinite.employee_management_system.entity.EmployeeTeam;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByStatus(EmployeeStatus status);
    List<Employee> getEmployeesByTeam(EmployeeTeam team);
    Employee getEmployeeById(Long employeeId);
    Employee updateEmployee(Long employeeId, Employee updateEmployee);
    void deactivateEmployee(Long employeeId);
    Employee getEmployeeByEmail(String email);
    boolean existsByEmployeeId(Long employeeId);
    Employee updateEmployeeStatus(Long employeeId, EmployeeStatus status);

}
