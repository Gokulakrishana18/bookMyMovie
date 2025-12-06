package com.example.stream.Logic;

import com.example.stream.model.Employee;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Component
public class day1 {



    public List<Employee> getEmployee() throws IOException {
        List<Employee> employees;
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = getClass().getResourceAsStream("/employees.json");
        employees = mapper.readValue(is, new TypeReference<List<Employee>>() {});
        return employees;
    }

    /*
     * Load the JSON into List<Employee> and print first 5 employees.
     * day one
     * */
    public void firstFiveEmployee() throws IOException {
        System.out.println("Inside the Method");
        List<Employee> employees = getEmployee();
        employees.stream().limit(5).forEach(System.out::println);
    }

}
