package eureka.service.student.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class StudentResponseDto {
    private Long studentId;
    private String studentName;
    private LocalDate dob;
    private String email;
    private Long deptId;
    private DepartmentResponseDto department;   // filled using Feign
}