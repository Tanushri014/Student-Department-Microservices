package eureka.service.student.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import eureka.service.student.dto.DepartmentResponseDto;

@FeignClient(name = "department")
public interface DepartmentClient {

    @GetMapping("/api/departments/{id}")
    DepartmentResponseDto getDepartmentById(@PathVariable("id") Long id);
}