package com.assignment.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.assignment.springboot.model.Employee;

/**
 * Spring Data JPA Repository for Employee Database Operations
 * Author: Shafi Qamar
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}