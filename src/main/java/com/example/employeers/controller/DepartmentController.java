package com.example.employeers.controller;
import com.example.employeers.service.DepartmentService;
import com.example.employeers.service.DepartmentService.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.employeers.service.DepartmentService.*;
import com.example.employeers.model.Employee;
import com.example.employeers.service.DepartmentService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/all")
    public Object getAllEmployees(@RequestParam(required = false) Integer departmentId) {
        if (departmentId == null) {
            return departmentService.groupEmployeesByDepartment();
        } else {
            return departmentService.getEmployeesByDepartment(departmentId);
        }
    }


    // Получить сотрудника с максимальной зарплатой по отделу
    @GetMapping("/max-salary")
    public Employee getMaxSalaryEmployee(@RequestParam("departmentId") int departmentId) {
        return departmentService.getMaxSalaryEmployee(departmentId);
    }

    // Получить сотрудника с минимальной зарплатой по отделу
    @GetMapping("/min-salary")
    public Employee getMinSalaryEmployee(@RequestParam("departmentId") int departmentId) {
        return departmentService.getMinSalaryEmployee(departmentId);
    }
}