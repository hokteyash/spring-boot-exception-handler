package com.hokte.exception_handling_demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmpUpdateDto {

    @Size(min = 1, message = "Name cannot be empty")
    private String name;

    @Min(value = 18, message = "Age should be greater than or equal to 18")
    private Integer age;

}
