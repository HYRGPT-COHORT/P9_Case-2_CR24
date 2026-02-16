package com.example.issue.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "issues")
public class Issue {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
 
    @Column
    private Integer assignee;      
 
    @Column(name = "created_by")
    private Integer createdBy;     
 
    @Column
    private Integer project;       
 
    @Column(name = "created_on")
    private LocalDate createdOn;  
 
    @Column(name = "last_updated")
    private LocalDate lastUpdated;
 
    @Column
    private String summary;       
 
    @Column
    private String description;   
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssuePriority priority;    
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueStatus status;        
 
	@Column
    private String sprint;         
 
    @Column(name = "story_point")
    private Integer storyPoint;    
 
    @Column
    private String tags;           
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;
    
    public Issue(Integer id, Integer assignee, Integer createdBy, Integer project, LocalDate createdOn,
			LocalDate lastUpdated, String summary, String description, IssuePriority priority, IssueStatus status,
			String sprint, Integer storyPoint, String tags, IssueType type) {
		super();
		this.id = id;
		this.assignee = assignee;
		this.createdBy = createdBy;
		this.project = project;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
		this.summary = summary;
		this.description = description;
		this.priority = priority;
		this.status = status;
		this.sprint = sprint;
		this.storyPoint = storyPoint;
		this.tags = tags;
		this.type = type;
	}
 
	public Integer getId() {
		return id;
	}
 
	public void setId(Integer id) {
		this.id = id;
	}
 
	public Integer getAssignee() {
		return assignee;
	}
 
	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}
 
	public Integer getCreatedBy() {
		return createdBy;
	}
 
	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}
 
	public Integer getProject() {
		return project;
	}
 
	public void setProject(Integer project) {
		this.project = project;
	}
 
	public LocalDate getCreatedOn() {
		return createdOn;
	}
 
	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}
 
	public LocalDate getLastUpdated() {
		return lastUpdated;
	}
 
	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}
 
	public String getSummary() {
		return summary;
	}
 
	public void setSummary(String summary) {
		this.summary = summary;
	}
 
	public String getDescription() {
		return description;
	}
 
	public void setDescription(String description) {
		this.description = description;
	}
 
	public IssuePriority getPriority() {
		return priority;
	}
 
	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}
 
	public IssueStatus getStatus() {
		return status;
	}
 
	public void setStatus(IssueStatus status) {
		this.status = status;
	}
 
	public String getSprint() {
		return sprint;
	}
 
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
 
	public Integer getStoryPoint() {
		return storyPoint;
	}
 
	public void setStoryPoint(Integer storyPoint) {
		this.storyPoint = storyPoint;
	}
 
	public String getTags() {
		return tags;
	}
 
	public void setTags(String tags) {
		this.tags = tags;
	}
 
	public IssueType getType() {
		return type;
	}
 
	public void setType(IssueType type) {
		this.type = type;
	}
 
	public Issue() {
		super();
	}
 
	@Override
	public String toString() {
		return "Issue [id=" + id + ", assignee=" + assignee + ", createdBy=" + createdBy + ", project=" + project
				+ ", createdOn=" + createdOn + ", lastUpdated=" + lastUpdated + ", summary=" + summary
				+ ", description=" + description + ", priority=" + priority + ", status=" + status + ", sprint="
				+ sprint + ", storyPoint=" + storyPoint + ", tags=" + tags + ", type=" + type + "]";
	}
 
}