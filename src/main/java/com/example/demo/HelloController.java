package com.example.demo;

import com.example.demo.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@Controller
public class HelloController {

    @GetMapping("/")
    public String hello(
            @RequestParam(name = "name", required = false, defaultValue = "Guest") String name,
            Model model
    ) {
        model.addAttribute("name", name);
        return "hello";
    }

    @GetMapping("/employees")
    public String showEmployees(Model model) {
        // Create sample employee data
        List<Employee> employees = Arrays.asList(
                new Employee("John Smith", "john.smith@company.com", "Engineering", "Software Engineer"),
                new Employee("Sarah Johnson", "sarah.j@company.com", "Marketing", "Marketing Manager"),
                new Employee("Mike Williams", "mike.w@company.com", "Sales", "Sales Director"),
                new Employee("Emily Davis", "emily.d@company.com", "HR", "HR Specialist"),
                new Employee("David Wilson", "david.w@company.com", "Engineering", "DevOps Engineer")
        );

        model.addAttribute("employees", employees);
        return "employees";
    }
}