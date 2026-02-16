package com.example.project.dto;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProjectResponseDTO {
	
	@Positive(message = "projectOwner must be a positive integer")
	@NotNull(message = "projectOwner is required")
	@Column(name = "project_owner", nullable = false)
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

	public ProjectResponseDTO() {
		super();
	}

	public ProjectResponseDTO(
			@Positive(message = "projectOwner must be a positive integer") @NotNull(message = "projectOwner is required") Integer projectOwner,
			@NotBlank(message = "projectName is required") @Size(max = 25, message = "projectName must be at most 25 characters") String projectName,
			@NotNull(message = "startDate is required") LocalDate startDate, LocalDate endDate) {
		super();
		this.projectOwner = projectOwner;
		this.projectName = projectName;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public Integer getProjectOwner() {
		return projectOwner;
	}

	public void setProjectOwner(Integer projectOwner) {
		this.projectOwner = projectOwner;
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

	@Override
	public String toString() {
		return "ProjectResponseDTO [projectOwner=" + projectOwner + ", projectName=" + projectName + ", startDate="
				+ startDate + ", endDate=" + endDate + "]";
	}
	
	

}
