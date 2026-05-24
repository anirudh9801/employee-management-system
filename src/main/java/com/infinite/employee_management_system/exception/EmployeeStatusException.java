package com.infinite.employee_management_system.exception;

import jakarta.servlet.http.HttpServletRequest;

public class EmployeeStatusException extends RuntimeException{
    public EmployeeStatusException(String message){
        super(message);
    }
}
