STREAMS & COLLECTORS PRACTICE - Employee Dataset
File: data/employees.json

Use this dataset (30 records) and implement the following exercises using Java Streams (and collectors where needed).
Prefer method-chaining and write readable code. Aim to solve each with a single stream pipeline where possible.

BASIC
1. Load the JSON into List<Employee> and print first 5 employees.
2. Get a List<String> of all employee names.
3. Get List<Employee> of employees whose rating > 3.
4. Count how many employees are in each department.

TRANSFORMATIONS
5. Create List<String> of all skill names (flattened, unique).
6. Create List<Skill> of all skills (flattened, include duplicates).
7. Get Map<String, List<Employee>> employees grouped by department.
8. Get Map<String, Long> count of employees per department.
9. Create Map<String, List<String>> mapping department -> list of employee names.

AGGREGATIONS
10. Find the Employee with highest salary.
11. Sum of all salaries.
12. Average salary per department (Map<String, Double>).

ADVANCED COLLECTORS
13. Map department -> total salary (summingInt).
14. Map department -> highest rated employee (use maxBy).
15. Map department -> List<String> of unique skill names (use flatMapping + toSet/toList).

PARTITIONING & MATCHING
16. Partition employees into senior (salary > 100000) and junior (<= 100000).
17. Check if any employee has skill 'Kubernetes'.
18. Check if all employees have rating >= 3.

SORTING & PAGINATION
19. Get top 5 highest paid employees.
20. Sort employees by name then by id.

TO_MAP & MERGING
21. Create Map<Integer, Employee> where key=id. (handle duplicates by keeping first)
22. Create Map<String, List<Employee>> where key=skillName (reverse mapping: skill -> list of employees)

REAL-WORLD SCENARIOS
23. For each skill, compute the average rating across all employees who have that skill.
24. For each department, list employee names sorted by salary descending.
25. Produce a report: Map<Department, Map<Rating, Long>> showing counts per rating per department.

CHALLENGE PROBLEMS
26. Create a frequency map of skill name occurrences across all employees (Map<String, Long>).
27. Find top 3 most common skills.
28. For each employee produce a DTO: {id, name, totalSkillRating, topSkillName}.
29. Partition employees by whether they have both 'Java' and 'SpringBoot'.
30. Given a list of employees, produce a CSV string: "id,name,department,salary" of employees with salary > 50000 joined by newline.

BONUS
31. Implement the same majority of queries using parallelStream - compare execution times for large datasets (explain observations).

