package com.example.miniproject;

import com.example.miniproject.model.dto.request.EmployeeDTO;
import com.example.miniproject.model.entity.Employee;
import com.example.miniproject.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void getAllEmployees_ReturnList() {
        List<Employee> employees = employeeService.getAllEmployees();
        assertEquals(0, employees.size());
    }

    @Test
    void getById_Found() {
        EmployeeDTO data = new EmployeeDTO("John", "Engineering", 100000D);
        Employee employee = employeeService.createEmployee(data);
        Employee foundEmployee = employeeService.findById(employee.getId());
        assertEquals(employee, foundEmployee);
    }

    @Test
    void getById_NotFound_ThrowException() {
        assertThrows(RuntimeException.class, () -> employeeService.findById(1L));
    }

    @Test
    void addEmployee_Success() {
        EmployeeDTO data = new EmployeeDTO("John", "Engineering", 100000D);
        Employee employee = employeeService.createEmployee(data);
        assertEquals(data.getFullName(), employee.getFullName());
        assertEquals(data.getDepartment(), employee.getDepartment());
        assertEquals(data.getSalary(), employee.getSalary());
    }

    @Test
    void deleteEmployee_RemovesCorrectElement() {
        EmployeeDTO data = new EmployeeDTO("John", "Engineering", 100000D);
        Employee employee = employeeService.createEmployee(data);
        employeeService.deleteEmployee(employee.getId());
        assertEquals(0, employeeService.getAllEmployees().size());
    }
}
