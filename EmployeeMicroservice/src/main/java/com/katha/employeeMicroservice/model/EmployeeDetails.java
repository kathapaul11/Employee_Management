package com.katha.employeeMicroservice.model;



import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class EmployeeDetails {

	@Id
	@Column(name="emp_id")
	private Integer id;
	private String firstName;
	private String lastName;
	private int salary;
	private String email;
	@OneToMany(cascade= CascadeType.ALL)
	@JoinColumn(name="emp_id",referencedColumnName = "emp_id", nullable=true)
	private List<JobDetail> allocatedJobs = new ArrayList<>();
	
}
