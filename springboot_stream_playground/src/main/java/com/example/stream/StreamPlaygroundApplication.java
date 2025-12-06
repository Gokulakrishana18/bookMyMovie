package com.example.stream;

import com.example.stream.Logic.day1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.stream.model.Employee;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@SpringBootApplication
public class StreamPlaygroundApplication {

    @Autowired
    public day1 day;

    public StreamPlaygroundApplication() throws Exception {
    }

    public static void main(String[] args) {
        SpringApplication.run(StreamPlaygroundApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(ObjectMapper mapper) {
        return args -> {
            InputStream is = StreamPlaygroundApplication.class.getResourceAsStream("/employees.json");
            if (is == null) {
                System.out.println("employees.json not found in resources!");
                return;
            }
            List<Employee> employees = mapper.readValue(is, new TypeReference<List<Employee>>() {});
            System.out.println("Loaded " + employees.size() + " employees");
            employees.stream().limit(3).forEach(System.out::println);
        };
    }

    @Bean
    public void callingMethod() throws IOException {
        day.firstFiveEmployee();
    }



}
