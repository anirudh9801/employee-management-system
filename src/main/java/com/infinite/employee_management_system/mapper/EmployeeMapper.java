package com.infinite.employee_management_system.mapper;

import com.infinite.employee_management_system.dto.EmployeeRequestDTO;
import com.infinite.employee_management_system.dto.EmployeeResponseDTO;
import com.infinite.employee_management_system.entity.Employee;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    private final ModelMapper modelMapper;

    //Spring automatically inject ModelMapper bean
    public EmployeeMapper(ModelMapper modelMapper) {

        this.modelMapper = modelMapper;
    }

    //EmployeeRequestDTO -> Entity  conversion
    public Employee toEntity(EmployeeRequestDTO employeeRequestDTO){
        return modelMapper.map(employeeRequestDTO,Employee.class);
    }

    //Entity -> EmployeeResponseDTO conversion
    public EmployeeResponseDTO toResponseDTO(Employee employee){
        return  modelMapper.map(employee,EmployeeResponseDTO.class);
    }
}
