package com.katha.employeeMicroservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.katha.employeeMicroservice.model.EmployeeDetails;

@Repository
public interface EmployeeDAO extends JpaRepository<EmployeeDetails, Integer> {

}
