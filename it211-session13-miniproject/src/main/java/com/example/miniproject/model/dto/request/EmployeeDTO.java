package com.example.miniproject.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class EmployeeDTO {
    @NotBlank(message = "Tên không được để trống")
    private String fullName;
    @NotBlank(message = "Bộ phận không được để trống")
    private String department;
    @NotNull(message = "Lương không được để trống")
    @Positive(message = "Lương phải là số dương")
    private Double salary;
}
