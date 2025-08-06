package com.cognitia.demo.repository;

import com.cognitia.demo.enitity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeDetailsRepository extends JpaRepository<Employee, Long> {

    Employee findByUsername(String username);
}
