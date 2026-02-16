package com.example.project.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "project")
public class Project {
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private Integer id;

	    @Column
	    private Integer projectOwner;

	    @Column
	    private String projectName;

	    @Column
	    private LocalDate startDate;

	    @Column
	    private LocalDate endDate;

		public Project() {
			super();
		}

		public Project(Integer id, Integer projectOwner, String projectName, LocalDate startDate, LocalDate endDate) {
			super();
			this.id = id;
			this.projectOwner = projectOwner;
			this.projectName = projectName;
			this.startDate = startDate;
			this.endDate = endDate;
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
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
			return "Project [id=" + id + ", projectOwner=" + projectOwner + ", projectName=" + projectName
					+ ", startDate=" + startDate + ", endDate=" + endDate + "]";
		}
	    
		
	    

}
