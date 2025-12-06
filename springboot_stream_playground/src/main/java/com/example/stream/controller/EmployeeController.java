package com.example.stream.controller;

import com.example.stream.model.Employee;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.List;

@RestController
public class EmployeeController {

    private final List<Employee> employees;

    public EmployeeController(ObjectMapper mapper) throws Exception {
        InputStream is = getClass().getResourceAsStream("/employees.json");
        this.employees = mapper.readValue(is, new TypeReference<List<Employee>>() {});
    }

    @GetMapping("/employees")
    public List<Employee> all() {
        return employees;
    }
}
