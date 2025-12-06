package com.example.stream.model;

import java.util.List;
import java.util.Objects;

public class Employee {
    private int id;
    private String name;
    private String department;
    private int salary;
    private int rating;
    private List<Skill> skillList;

    public Employee() {}

    public Employee(int id, String name, String department, int salary, int rating, List<Skill> skillList) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.rating = rating;
        this.skillList = skillList;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getSalary() { return salary; }
    public void setSalary(int salary) { this.salary = salary; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public java.util.List<Skill> getSkillList() { return skillList; }
    public void setSkillList(java.util.List<Skill> skillList) { this.skillList = skillList; }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", dept='" + department + '\'' +
                ", salary=" + salary +
                ", rating=" + rating +
                ", skills=" + skillList +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
