package com.example.SpringSecurityExample.controller;

import com.example.SpringSecurityExample.model.Employee;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {

    List<Employee> employees = new ArrayList<>(List.of(new Employee(1,"Vetri",2000),new Employee(2,"Vel",3000)));

    @GetMapping("/employees")
    public List<Employee> getEmployees()
    {
        return employees;
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee e)
    {
        employees.add(e);
        return e;
    }
}
