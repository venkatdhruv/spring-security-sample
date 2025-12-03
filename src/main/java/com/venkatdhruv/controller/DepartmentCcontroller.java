package com.venkatdhruv.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/department")
public class DepartmentCcontroller {

    private record Department(Integer id, String name) {
    }

    private List<Department> departments = new ArrayList<>(List.of(new Department(1, "IT"), new Department(2, "HR"), new Department(3, "Finance")));

    @GetMapping
    public List<Department> getDepartments() {
        return departments;
    }

    @PostMapping
    public Department saveDepartment(@RequestBody Department department) {
         departments.add(department);
        return department;
    }
    

}
