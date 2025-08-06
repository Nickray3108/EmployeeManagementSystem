package com.cognitia.demo.controller;

import com.cognitia.demo.enitity.Role;
import com.cognitia.demo.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
public class RoleController {


    @Autowired
    EmployeeService employeeService;

    @PostMapping("/addRole")
    public ResponseEntity<String> addRole(@RequestBody Role role) {
        employeeService.addRole(role);
        return new ResponseEntity<>(HttpStatus.CREATED) ;
    }

    @GetMapping("/getRole")
    public List<Role> getRoles() {
        return employeeService.getRoles() ;
    }


}
