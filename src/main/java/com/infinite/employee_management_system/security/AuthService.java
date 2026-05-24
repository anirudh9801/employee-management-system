package com.infinite.employee_management_system.security;

import com.infinite.employee_management_system.entity.Employee;
import com.infinite.employee_management_system.exception.InvalidCredentialsException;
import com.infinite.employee_management_system.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    public String login(String email, String password){
        Employee employee = employeeRepository.findByEmployeeEmail(email);
        log.info("The Email given by the client during login is: "+employee.getEmployeeEmail());
        if(employee==null){
            throw new InvalidCredentialsException("Invalid email or password");
        }
        if(!passwordEncoder.matches(password,employee.getEmployeePassword())){
            throw new InvalidCredentialsException("Invalid email or password");
        }
        String token = JwtUtil.generateToken(employee.getEmployeeEmail(),employee.getRole().name());
        return token;
    }

}
