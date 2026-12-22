package eureka.service.department.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import eureka.service.department.entity.Department;


public interface DepartmentRepository extends JpaRepository<Department, Long>{
	boolean existsByDeptName(String deptName);

}
