package com.example.miniproject.controller;

import com.example.miniproject.model.dto.request.EmployeeDTO;
import com.example.miniproject.model.dto.response.ApiDataResponse;
import com.example.miniproject.model.entity.Employee;
import com.example.miniproject.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(value = "", produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public ResponseEntity<ApiDataResponse<List<Employee>>> getAllEmployees() {
        log.info("GET /api/employees called");
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get all employees successfully",
                employeeService.getAllEmployees(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping(value = "/{id}", produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public ResponseEntity<ApiDataResponse<Employee>> getEmployeeById(@PathVariable Long id) {
        log.info("GET /api/employees/{id} called");
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get employee by id successfully",
                employeeService.findById(id),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping(value = "", produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public ResponseEntity<ApiDataResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {
        log.info("POST /api/employees called");
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create employee successfully",
                employeeService.createEmployee(employeeDTO),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping(value = "/{id}", produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
    })
    public ResponseEntity<ApiDataResponse<Employee>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO employeeDTO
    ) {
        log.info("PUT /api/employees/{id} called");
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Update employee successfully",
                employeeService.updateEmployee(id, employeeDTO),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Void>> deleteEmployee(@PathVariable Long id) {
        log.info("DELETE /api/employees/{id} called");
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
