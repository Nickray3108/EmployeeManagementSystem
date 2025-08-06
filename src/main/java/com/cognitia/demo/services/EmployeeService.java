package com.cognitia.demo.services;

import com.cognitia.demo.dto.EmployeeDto;
import com.cognitia.demo.enitity.Employee;
import com.cognitia.demo.enitity.Role;
import com.cognitia.demo.exception.EmployeeNotFoundException;
import com.cognitia.demo.repository.EmployeeDetailsRepository;
import com.cognitia.demo.repository.RoleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeDetailsRepository employeeRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;



    public Employee getEmployee(Long id) {
        try {
            logger.info("Fetching data for Employee from database for id: {}", id);
            return employeeRepository.findById(id).get();
        } catch (RuntimeException ex) {
            logger.error("Error fetching employee with id {}: {}", id, ex.getMessage());
            throw new EmployeeNotFoundException("Employee with id " + id + " not found");
        }
    }

    public List<Employee> getAllEmployeeList() {
        return employeeRepository.findAll();
    }

    public void addEmployee(EmployeeDto employeeDto) {

        try {

            Employee employee = new Employee();
            employee.setName(employeeDto.getName());
            employee.setEmail(employeeDto.getEmail());
            employee.setUsername(employeeDto.getUsername());

            logger.info("Encoding password for employee: {}", employeeDto.getUsername());
            employee.setPassword(passwordEncoder.encode(employeeDto.getPassword()));

            logger.info("Trying to fetch role for roleId: {} ", employeeDto.getRoleId());
            // Get role by id from DB
            Role role = roleRepository.findById(employeeDto.getRoleId()).orElseThrow();

            logger.info("The role is successfully retrieved for role ID: {} ", role.getId());

            employee.setRole(role);

            employeeRepository.saveAndFlush(employee);
        } catch (NoSuchElementException ex) {
            throw new EmployeeNotFoundException("Error while adding employee: " + "Invalid Role Id is provided");
        }
    }

    public String updateEmployee(Long id, Employee employee) {

        return "Employee updated successfully";
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }


    public void addRole(Role role) {
        roleRepository.saveAndFlush(role);
    }

    public List<Role> getRoles() {
        return roleRepository.findAll();
    }


}
