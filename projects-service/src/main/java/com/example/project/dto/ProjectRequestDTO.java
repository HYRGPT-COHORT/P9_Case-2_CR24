package com.example.project.dto;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProjectRequestDTO {
	
	@NotBlank(message = "projectowner is required")
	@Positive(message = "projectOwner must be a positive id")
	private Integer projectOwner;

	@NotBlank(message = "projectName is required")
	@Size(max = 25, message = "projectName must be at most 25 characters")
	@Column(name = "project_name", nullable = false, length = 25)
	private String projectName;

	@NotNull(message = "startDate is required")
	@Column(name = "start_date", nullable = false)
	private LocalDate startDate;

	@Column(name = "end_date")
	private LocalDate endDate;

	public ProjectRequestDTO() {
		super();
	}

	public ProjectRequestDTO(
			@NotBlank(message = "projectName is required") @Size(max = 25, message = "projectName must be at most 25 characters") String projectName,
			@NotNull(message = "startDate is required") LocalDate startDate, LocalDate endDate) {
		super();
		this.projectName = projectName;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public Integer getProjectOwner() {
		return projectOwner;
	}

	public void setProjectOwner(Integer projectOwner) {
		this.projectOwner = projectOwner;
	}

	@Override
	public String toString() {
		return "ProjectRequestDTO [projectName=" + projectName + ", startDate=" + startDate + ", endDate=" + endDate
				+ "]";
	}
	
	

}
