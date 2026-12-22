package eureka.service.student.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import eureka.service.student.client.DepartmentClient;
import eureka.service.student.dto.DepartmentResponseDto;
import eureka.service.student.dto.StudentRequestDto;
import eureka.service.student.dto.StudentResponseDto;
import eureka.service.student.entity.Student;
import eureka.service.student.exception.DuplicateResourceException;
import eureka.service.student.exception.ResourceNotFoundException;
import eureka.service.student.repository.StudentRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final DepartmentClient departmentClient;

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("studentId", "studentName", "email", "dob");

    @Override
    @Transactional
    public StudentResponseDto createStudent(StudentRequestDto dto) {
        // 1. department must exist (404 if not)
        DepartmentResponseDto dept = fetchDepartment(dto.getDeptId());

        // 2. duplicate email (409)
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Student with this email already exists");
        }

        // 3. build and save
        Student s = new Student();
        s.setStudentName(dto.getStudentName());
        s.setDob(dto.getDob());
        s.setEmail(dto.getEmail());
        s.setDeptId(dto.getDeptId());

        Student saved = studentRepository.save(s);
        return mapToResponse(saved, dept);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponseDto getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return mapToResponse(student, fetchDepartment(student.getDeptId()));
    }

    @Override
    @Transactional
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

        DepartmentResponseDto dept = fetchDepartment(dto.getDeptId());

        if (!student.getEmail().equals(dto.getEmail())
                && studentRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Student with this email already exists");
        }

        student.setStudentName(dto.getStudentName());
        student.setEmail(dto.getEmail());
        student.setDob(dto.getDob());
        student.setDeptId(dto.getDeptId());

        return mapToResponse(studentRepository.save(student), dept);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponseDto> getAllStudents(int page, int size, String sortBy, String direction) {
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            sortBy = "studentId";
        }
        page = Math.max(page, 0);
        size = Math.min(Math.max(size, 1), 100);

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return studentRepository.findAll(pageable)
                .map(s -> mapToResponse(s, fetchDepartment(s.getDeptId())));
    }

    // ---------- helpers ----------

    private DepartmentResponseDto fetchDepartment(Long deptId) {
        try {
            return departmentClient.getDepartmentById(deptId);
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException("Department not found with id: " + deptId);
        }
    }

    private StudentResponseDto mapToResponse(Student s, DepartmentResponseDto dept) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setStudentId(s.getStudentId());
        dto.setStudentName(s.getStudentName());
        dto.setDob(s.getDob());
        dto.setEmail(s.getEmail());
        dto.setDeptId(s.getDeptId());
        dto.setDepartment(dept);
        return dto;
    }
}