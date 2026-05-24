package com.infinite.employee_management_system.service;

import com.infinite.employee_management_system.entity.Employee;
import com.infinite.employee_management_system.entity.EmployeeStatus;
import com.infinite.employee_management_system.entity.EmployeeTeam;
import com.infinite.employee_management_system.exception.DuplicateEmployeeException;
import com.infinite.employee_management_system.exception.EmployeeNotFoundException;
import com.infinite.employee_management_system.exception.EmployeeStatusException;
import com.infinite.employee_management_system.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public Employee createEmployee(Employee employee) {
        log.info("inside createEmployee method.....");
        //Checking Employee already exist or not.
        Employee existingEmployee  = employeeRepository.findByEmployeeEmail(employee.getEmployeeEmail());
        log.info("existing employee is: "+employee.getEmployeeEmail());
        if(existingEmployee!=null){
            throw new DuplicateEmployeeException("Employee already exists with the email: "+employee.getEmployeeEmail());
        }
        //Setting the password for the employee -> Hashed
        employee.setEmployeePassword(
                passwordEncoder.encode(employee.getEmployeePassword())
        );
        //Set the status of the employee "ACTIVATED" by Default.
        employee.setEmployeeStatus(EmployeeStatus.ACTIVATED);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public List<Employee> getEmployeesByStatus(EmployeeStatus status) {
        return employeeRepository.findByEmployeeStatus(status);
    }

    @Override
    public List<Employee> getEmployeesByTeam(EmployeeTeam team) {

        return employeeRepository.findByEmployeeTeam(team);
    }

    @Override
    public Employee getEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found With Id: "+employeeId));
    }

    @Override
    public Employee updateEmployee(Long employeeId, Employee updateEmployee) {
        Employee existingEmployee  = employeeRepository.findById(employeeId)
                .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found With Id: "+employeeId));
        existingEmployee.setEmployeeName(updateEmployee.getEmployeeName());
        existingEmployee.setEmployeeEmail(updateEmployee.getEmployeeEmail());
        existingEmployee.setEmployeePhoneNumber(updateEmployee.getEmployeePhoneNumber());
        existingEmployee.setEmployeeOfficeLocation(updateEmployee.getEmployeeOfficeLocation());
        existingEmployee.setEmployeeTeam(updateEmployee.getEmployeeTeam());
        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deactivateEmployee(Long employeeId) {
        //Finding the employee existence in the system
        Employee exsistingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(()->new EmployeeNotFoundException("Employee Not Found with id: "+employeeId));
        //Checking if Employee is already deactivated in the system
        if(exsistingEmployee.getEmployeeStatus()==EmployeeStatus.DEACTIVATED){
            throw new EmployeeStatusException("Employee is already deactivated.");
        }
        //if employee found then deactivate it.
        exsistingEmployee.setEmployeeStatus(EmployeeStatus.DEACTIVATED);
        employeeRepository.save(exsistingEmployee);

    }

    @Override
    public Employee getEmployeeByEmail(String email) {
        Employee employee = employeeRepository.findByEmployeeEmail(email);
        if(employee == null){
            throw new EmployeeNotFoundException("Employee not found with email: " + email);
        }
        return employee;
    }

    @Override
    public boolean existsByEmployeeId(Long employeeId) {
        return employeeRepository.existsById(employeeId);
    }

    @Override
    public Employee updateEmployeeStatus(Long employeeId, EmployeeStatus status) {
        Employee exsistingEmployee = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new EmployeeNotFoundException("Employee not found with id: " + employeeId));

        //Cheking if the status is already same
        if(exsistingEmployee.getEmployeeStatus()==status){
            throw new EmployeeStatusException("Employee status is already: "+status);
        }
        exsistingEmployee.setEmployeeStatus(status);
        return employeeRepository.save(exsistingEmployee);
    }
}
