package com.example.miniproject.model.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.concurrent.atomic.AtomicLong;

@NoArgsConstructor
@Data
@JacksonXmlRootElement(localName = "employee")
public class Employee {
    private static AtomicLong generator = new AtomicLong(1);
    private Long id;
    private String fullName;
    private String department;
    private Double salary;

    public Employee(String fullName, String department, Double salary) {
        this.id = generator.getAndIncrement();
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
    }
}
