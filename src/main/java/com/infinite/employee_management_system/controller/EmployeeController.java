package com.infinite.employee_management_system.controller;

import com.infinite.employee_management_system.dto.EmployeeRequestDTO;
import com.infinite.employee_management_system.dto.EmployeeResponseDTO;
import com.infinite.employee_management_system.dto.EmployeeStatusUpdateDTO;
import com.infinite.employee_management_system.entity.Employee;
import com.infinite.employee_management_system.entity.EmployeeStatus;
import com.infinite.employee_management_system.entity.EmployeeTeam;
import com.infinite.employee_management_system.mapper.EmployeeMapper;
import com.infinite.employee_management_system.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
@Tag(name = "Employee APIs", description = "Operations related to Employee Management")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final EmployeeMapper employeeMapper;

    public EmployeeController(EmployeeService employeeService, EmployeeMapper employeeMapper) {
        this.employeeService = employeeService;
        this.employeeMapper = employeeMapper;
    }

    //Create Employee
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(
            summary = "Create a new employee",
            description = "This API is used to create a new employee in the system"
    )
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "200", description = "Employee created successfully"),
                    @ApiResponse(responseCode = "400", description = "Validation failed"),
                    @ApiResponse(responseCode = "409", description = "Duplicate employee")
            }
    )
    public EmployeeResponseDTO createEmployee(@Valid @RequestBody EmployeeRequestDTO employeeRequestDTO){
        //Conversion from (Request)DTO -> Entity
        Employee employee = employeeMapper.toEntity(employeeRequestDTO);
        //Service Call
        Employee savedEmployee = employeeService.createEmployee(employee);
        //Conversion from Entity to DTO (Response)
        EmployeeResponseDTO employeeResponseDTO = employeeMapper.toResponseDTO(savedEmployee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeResponseDTO).getBody();
    }
    //Update Employee
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public EmployeeResponseDTO updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDTO employeeRequestDTO){
        //Conversion from (Request)DTO -> Entity
        Employee employee = employeeMapper.toEntity(employeeRequestDTO);
        //Service Call
        Employee updatedEmployee = employeeService.updateEmployee(id,employee);
        //Conversion from Entity to DTO (Response)
        EmployeeResponseDTO employeeResponseDTO = employeeMapper.toResponseDTO(updatedEmployee);

        return  ResponseEntity.status(HttpStatus.OK).body(employeeResponseDTO).getBody();

    }
    //Update Employee Status(ACTIVATED/DEACTIVATED)
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EmployeeResponseDTO> updateEmployeeStatus(@PathVariable Long id, @RequestBody EmployeeStatusUpdateDTO employeeStatusUpdateDTO){
        //Service Call
        Employee updatedEmployeeStatus = employeeService.updateEmployeeStatus(id, employeeStatusUpdateDTO.getEmployeeStatus());
        //Conversion from Entity to DTO (Response)
        EmployeeResponseDTO employeeResponseDTO = employeeMapper.toResponseDTO(updatedEmployeeStatus);
        return ResponseEntity.status(HttpStatus.OK).body(employeeResponseDTO);
    }
    //Get All Employees
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<EmployeeResponseDTO> getAllEmployees(){
        //Service call
        List<Employee> employees = employeeService.getAllEmployees();
        //Entity -> Response DTO
        List<EmployeeResponseDTO> responseDTOList = new ArrayList<>();
        for(Employee employee : employees){
            EmployeeResponseDTO dto = employeeMapper.toResponseDTO(employee);
            responseDTOList.add(dto);
        }
        return ResponseEntity.status(HttpStatus.OK).body(responseDTOList).getBody();
    }
    //Get Employees by Status
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<EmployeeResponseDTO> getEmployeeByStatus(@PathVariable EmployeeStatus status){
        List<Employee> employees = employeeService.getEmployeesByStatus(status);
        //Entity -> Response DTO
        List<EmployeeResponseDTO> responseDTOList = new ArrayList<>();
        for(Employee employee : employees){
            EmployeeResponseDTO dto = employeeMapper.toResponseDTO(employee);
            responseDTOList.add(dto);
        }
        return ResponseEntity.status(HttpStatus.OK).body(responseDTOList).getBody();
    }
    //Get Employee By Team
    @GetMapping("/team/{team}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<EmployeeResponseDTO> getEmployeesByTeam(@PathVariable EmployeeTeam team){
        List<Employee> employees = employeeService.getEmployeesByTeam(team);
        //Entity -> Response DTO
        List<EmployeeResponseDTO> responseDTOList = new ArrayList<>();
        for(Employee employee : employees){
            EmployeeResponseDTO dto = employeeMapper.toResponseDTO(employee);
            responseDTOList.add(dto);
        }
        return ResponseEntity.status(HttpStatus.OK).body(responseDTOList).getBody();
    }
    //Get Employee By Id
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public EmployeeResponseDTO getEmployeeById(@PathVariable Long id){
        //Call Service
        Employee employee = employeeService.getEmployeeById(id);
        //Entity -> Response DTO
        EmployeeResponseDTO dto = employeeMapper.toResponseDTO(employee);
        return ResponseEntity.status(HttpStatus.OK).body(dto).getBody();
    }
    //Get Employee By Id
    @GetMapping("/email/{email}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public EmployeeResponseDTO getEmployeeByEmail(@PathVariable String email){
        //Call Service
        Employee employee = employeeService.getEmployeeByEmail(email);
        //Entity -> Response DTO
        EmployeeResponseDTO dto = employeeMapper.toResponseDTO(employee);
        return ResponseEntity.status(HttpStatus.OK).body(dto).getBody();
    }
    //Exsists by Id or Not
    @GetMapping("/{id}/exists")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<Boolean> existsByEmployeeId(@PathVariable Long id){
        //Service Call
        boolean employee = employeeService.existsByEmployeeId(id);
        //Entity -> Response DTO
        return  ResponseEntity.ok(employee);
    }
    //Soft Delete or Deactive Employee form the system
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deactivateEmployee(@PathVariable Long id){
        employeeService.deactivateEmployee(id);
        return ResponseEntity.noContent().build();
    }

}
