package eureka.service.student.service;

import org.springframework.data.domain.Page;

import eureka.service.student.dto.StudentRequestDto;
import eureka.service.student.dto.StudentResponseDto;

public interface StudentService {
	StudentResponseDto createStudent(StudentRequestDto dto);
	StudentResponseDto getStudentById(Long id);
	void deleteStudent(Long id);
	StudentResponseDto updateStudent(Long id, StudentRequestDto dto);
	
	Page<StudentResponseDto> getAllStudents(int page,int size,String sortBy,String direction);
}
