package Day01_21_11;

import java.util.List;
import java.util.Objects;

public class Employee {

    private String name;
    
    private String salary;
    
    private String department;
    
    private List<skill> skillList;
    public  Employee(){
    }

    public Employee(String name, String salary, String department, List<skill> skillList) {
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.skillList = skillList;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<skill> getSkillList() {
        return skillList;
    }

    public void setSkillList(List<skill> skillList) {
        this.skillList = skillList;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee Employee = (Employee) o;
        return Objects.equals(name, Employee.name) && Objects.equals(salary, Employee.salary) && Objects.equals(department, Employee.department) && Objects.equals(skillList, Employee.skillList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, salary, department, skillList);
    }
}
