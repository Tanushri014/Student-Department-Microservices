package eureka.service.department.service;

import java.util.List;

import eureka.service.department.dto.DepartmentRequestDto;
import eureka.service.department.dto.DepartmentResponseDto;

public interface DepartmentService {
    DepartmentResponseDto createDepartment(DepartmentRequestDto dto);
    DepartmentResponseDto getDepartmentById(Long id);
    List<DepartmentResponseDto> getAllDepartments();
    DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto);
    void deleteDepartment(Long id);
   
}