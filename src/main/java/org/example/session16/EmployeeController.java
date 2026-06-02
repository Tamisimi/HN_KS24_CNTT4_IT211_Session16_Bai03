package org.example.session16;

import org.example.session16.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyễn Công Hưởng", 15000.0),
                new Employee(2L, "Phạm Tuấn Bình", 12000.0),
                new Employee(3L, "Trần Thị Lan Anh", 18000.0)
        );
    }
}