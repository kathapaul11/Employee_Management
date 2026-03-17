package com.katha.jobsmoduleMicroservice.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class JobDetail {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int jobId;
	
	@NotNull
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern ="DD-MM-YYYY HH:MM")
	private String startdateNtime;
	
	@NotNull
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern ="DD-MM-YYYY HH:MM")
	private String enddateNtime;
	
	@NotNull
	private int profitValue;
	
	private String status; 
	
	@Column(insertable = false, nullable = true)
	private Integer emp_id;
	
	//Status can be “Not started”, “In progress”, “aborted”, “completed”

}
