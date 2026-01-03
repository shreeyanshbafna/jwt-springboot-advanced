package com.example.jwt.controller;

import com.example.jwt.entity.Employee;
import com.example.jwt.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepo repo;

    @GetMapping
    public List<Employee> all(){ return repo.findAll(); }

    @PostMapping
    public Employee create(@RequestBody Employee e){ return repo.save(e); }
}
