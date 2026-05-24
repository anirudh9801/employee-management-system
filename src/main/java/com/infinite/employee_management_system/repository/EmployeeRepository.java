package com.infinite.employee_management_system.repository;

import com.infinite.employee_management_system.entity.Employee;
import com.infinite.employee_management_system.entity.EmployeeStatus;
import com.infinite.employee_management_system.entity.EmployeeTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Employee findByEmployeeEmail(String employeeEmail);

    List<Employee> findByEmployeeStatus(EmployeeStatus status);

    List<Employee> findByEmployeeTeam(EmployeeTeam team);
}
