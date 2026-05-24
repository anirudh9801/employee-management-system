package com.infinite.employee_management_system.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleEmployeeNotFound(EmployeeNotFoundException ex, HttpServletRequest request){
        log.error("Employee not found: {}",ex.getMessage(),ex);
        ErrorResponse error = new ErrorResponse(LocalDateTime.now()
                ,HttpStatus.NOT_FOUND.value(),
                "Employee Not Found"
                , ex.getMessage(),request.getRequestURI() );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    @ExceptionHandler(DuplicateEmployeeException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateEmployee(DuplicateEmployeeException ex, HttpServletRequest request){
        ErrorResponse error = new ErrorResponse(LocalDateTime.now()
                ,HttpStatus.CONFLICT.value(), "Duplicate Employee",
                ex.getMessage(),request.getRequestURI());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
    }
    @ExceptionHandler(EmployeeStatusException.class)
    public ResponseEntity<ErrorResponse> handleStatusException(EmployeeStatusException ex, HttpServletRequest request){
        ErrorResponse error = new ErrorResponse(LocalDateTime.now()
                ,HttpStatus.BAD_REQUEST.value(), "Invalid Status Operation",
                ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex, HttpServletRequest request){
        log.error("Unexpected error occurred: "+ex);
        ErrorResponse error = new ErrorResponse(LocalDateTime.now()
                ,HttpStatus.INTERNAL_SERVER_ERROR.value()
                ,"Internal Server Error","Something Went Wrong"
                ,request.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request){
        List<String> errors = new ArrayList<>();
        for(FieldError error : ex.getBindingResult().getFieldErrors()){
            errors.add(error.getDefaultMessage());
        }
        String message = String.join("||",errors);
        log.error("Validation Failed: "+message);
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now()
                ,HttpStatus.BAD_REQUEST.value()
                , "Validation Failed"
                ,message,request.getRequestURI());

        return ResponseEntity.badRequest().body(errorResponse);
    }
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleJsonParseException(HttpMessageNotReadableException ex, HttpServletRequest request){
        String message = "Invalid Request Body";
        if(ex.getMessage().contains("EmployeeTeam")){
            message = "Employee team is required or invalid";
        }
        log.error("Invalid Input: "+message +" , " +ex);
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now()
                ,HttpStatus.BAD_REQUEST.value(), "Invalid Request"
                ,message,request.getRequestURI());

        return ResponseEntity.badRequest().body(errorResponse);
    }
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleInvalidCredentials(InvalidCredentialsException ex, HttpServletRequest request){
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now()
        ,HttpStatus.UNAUTHORIZED.value()
        ,"Unauthorized",
                ex.getMessage()
        ,request.getRequestURI());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);

    }

}
