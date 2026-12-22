package eureka.service.department.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "student")
public interface StudentClient {

    @GetMapping("/api/students/exists/department/{deptId}")
    boolean hasStudents(@PathVariable("deptId") Long deptId);
}
