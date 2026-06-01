package com.example.miniproject.service;

import com.example.miniproject.model.dto.request.EmployeeDTO;
import com.example.miniproject.model.entity.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class EmployeeService {
    private List<Employee> employees;

    public EmployeeService() {
        this.employees = new ArrayList<>();
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee createEmployee(EmployeeDTO employeeDTO) {
        Employee newEmployee = new Employee(employeeDTO.getFullName(), employeeDTO.getDepartment(), employeeDTO.getSalary());
        employees.add(newEmployee);
        return newEmployee;
    }

    public Employee findById(Long id) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Nhân viên không tồn tại");
                    return new RuntimeException("");
                });
    }

    public Employee updateEmployee(Long id, EmployeeDTO employeeDTO) {
        Employee existingEmployee = findById(id);
        existingEmployee.setFullName(employeeDTO.getFullName());
        existingEmployee.setDepartment(employeeDTO.getDepartment());
        existingEmployee.setSalary(employeeDTO.getSalary());
        return existingEmployee;
    }

    public void deleteEmployee(Long id) {
        Employee employee = findById(id);
        employees.remove(employee);
    }
}
