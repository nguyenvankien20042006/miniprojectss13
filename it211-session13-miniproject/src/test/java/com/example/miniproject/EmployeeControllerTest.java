package com.example.miniproject;

import com.example.miniproject.controller.EmployeeController;
import com.example.miniproject.model.dto.request.EmployeeDTO;
import com.example.miniproject.model.entity.Employee;
import com.example.miniproject.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {
    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAll_Success() throws Exception {
        Employee employee = new Employee();
        employee.setFullName("John");
        employee.setDepartment("Engineering");
        employee.setSalary(100000D);

        when(employeeService.getAllEmployees())
                .thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].fullName").value("John"))
                .andExpect(jsonPath("$.data[0].department").value("Engineering"))
                .andExpect(jsonPath("$.data[0].salary").value(100000.0));
    }

    @Test
    void getById_Success() throws Exception {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setFullName("John");
        employee.setDepartment("Engineering");
        employee.setSalary(100000D);

        when(employeeService.findById(1L))
                .thenReturn(employee);

        mockMvc.perform(get("/api/employees/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.fullName").value("John"))
                .andExpect(jsonPath("$.data.department").value("Engineering"))
                .andExpect(jsonPath("$.data.salary").value(100000.0));
    }

    @Test
    void getById_NotFound() throws Exception {
        when(employeeService.findById(99L))
                .thenThrow(new RuntimeException("Employee not found"));

        mockMvc.perform(get("/api/employees/{id}", 99L))
                .andExpect(status().isNotFound());
    }

    @Test
    void createEmployee_Success() throws Exception {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setFullName("John");
        dto.setDepartment("Engineering");
        dto.setSalary(100000D);

        Employee employee = new Employee();
        employee.setId(1L);
        employee.setFullName("John");
        employee.setDepartment("Engineering");
        employee.setSalary(100000D);

        when(employeeService.createEmployee(any(EmployeeDTO.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/api/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(new ObjectMapper().writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.fullName").value("John"))
                .andExpect(jsonPath("$.data.department").value("Engineering"))
                .andExpect(jsonPath("$.data.salary").value(100000.0));
    }
}
