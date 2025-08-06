package com.cognitia.demo.controller;

import com.cognitia.demo.dto.EmployeeDto;
import com.cognitia.demo.enitity.Employee;
import com.cognitia.demo.exception.InvalidDataExcpetion;
import com.cognitia.demo.services.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/employee")
@Tag(name = "Employee Management", description = "APIs for managing employee details")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    EmployeeService employeeService;

    //ResponseEntity

    @GetMapping(value = "/getEmployeeDetails/{id}", produces = "application/json")
    @Operation(summary = "Get Employee Details", description = "Fetches details of an employee by ID")
    public Employee getEmployee(@PathVariable Long id) {

        logger.info("Fetching employee details for ID: {}", id);

        if (id == null || id <= 0) {
            logger.error("Invalid Employee ID provided: {}", id);
            throw new InvalidDataExcpetion("Invalid Employee Id has been provided");
        }
        return employeeService.getEmployee(id);
    }

    @GetMapping("/getAllEmployeeDetails")
    @Operation(summary = "Get All Employee List", description = "Fetches details of an employee by ID")
    public ResponseEntity<List<Employee>> getAllEmployeeList() {
        return new ResponseEntity<>(employeeService.getAllEmployeeList(), HttpStatus.OK);
    }


    @PostMapping(value = "/addEmployee", consumes = "application/json")
    @Operation(summary = "Add Employee", description = "Adds a new employee to the system")
    public ResponseEntity<String> addEmployee(@Valid @RequestBody EmployeeDto employeeDto) {
        employeeService.addEmployee(employeeDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    //PUT
    @PutMapping("/updateEmployee/{id}")
    public ResponseEntity<String> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        return new ResponseEntity<>(employeeService.updateEmployee(id, employeeDetails), HttpStatus.OK);
    }

    //DELETE
    @DeleteMapping("/deleteEmployee/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
