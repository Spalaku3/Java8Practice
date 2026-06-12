package com.shiva.latestPractice.Strings;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public int getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class StreamsPractice3 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Raja", 60000),
                new Employee("Alice", 45000),
                new Employee("Bob", 75000),
                new Employee("Bob", 50000)
        );

        List<String> ls =employees.stream().filter(t ->t.getSalary() > 50000).map(Employee::getName).collect(Collectors.toList());
        System.out.println(ls);

        Map<String, List<Employee>> kl = employees.stream().collect(Collectors.groupingBy(Employee::getName));
        System.out.println(kl);
    }
}
