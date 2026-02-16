package com.example.project.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public class IssueResponseDTO {

    @NotNull(message = "project is required")
    @Positive(message = "project must be a positive id")
    private Integer project;

    @Positive(message = "assignee must be a positive id")
    private Integer assignee;

    @NotNull(message = "createdBy is required")
    @Positive(message = "createdBy must be a positive id")
    private Integer createdBy;

    // Typically set by backend; keep optional unless your API requires them
    private LocalDate createdOn;
    private LocalDate lastUpdated;

    @NotBlank(message = "summary is required")
    @Size(max = 255, message = "summary must be <= 255 characters")
    private String summary;

    @Size(max = 255, message = "description must be <= 255 characters")
    private String description;

    @Size(max = 255, message = "sprint must be <= 255 characters")
    private String sprint;

    @PositiveOrZero(message = "storyPoint must be 0 or greater")
    private Integer storyPoint;

    @Size(max = 255, message = "tags must be <= 255 characters")
    private String tags;

    // DB is ENUM(...); validate presence + size (use @Pattern once you know allowed values)
    @NotBlank(message = "priority is required")
    @Size(max = 50, message = "priority must be <= 50 characters")
    private String priority;

    @NotBlank(message = "status is required")
    @Size(max = 50, message = "status must be <= 50 characters")
    private String status;

    @NotBlank(message = "type is required")
    @Size(max = 50, message = "type must be <= 50 characters")
    private String type;
    
    

    public IssueResponseDTO() {
		super();
	}
    
    
	public IssueResponseDTO(
			@NotNull(message = "project is required") @Positive(message = "project must be a positive id") Integer project,
			@Positive(message = "assignee must be a positive id") Integer assignee,
			@NotNull(message = "createdBy is required") @Positive(message = "createdBy must be a positive id") Integer createdBy,
			LocalDate createdOn, LocalDate lastUpdated,
			@NotBlank(message = "summary is required") @Size(max = 255, message = "summary must be <= 255 characters") String summary,
			@Size(max = 255, message = "description must be <= 255 characters") String description,
			@Size(max = 255, message = "sprint must be <= 255 characters") String sprint,
			@PositiveOrZero(message = "storyPoint must be 0 or greater") Integer storyPoint,
			@Size(max = 255, message = "tags must be <= 255 characters") String tags,
			@NotBlank(message = "priority is required") @Size(max = 50, message = "priority must be <= 50 characters") String priority,
			@NotBlank(message = "status is required") @Size(max = 50, message = "status must be <= 50 characters") String status,
			@NotBlank(message = "type is required") @Size(max = 50, message = "type must be <= 50 characters") String type) {
		super();
		this.project = project;
		this.assignee = assignee;
		this.createdBy = createdBy;
		this.createdOn = createdOn;
		this.lastUpdated = lastUpdated;
		this.summary = summary;
		this.description = description;
		this.sprint = sprint;
		this.storyPoint = storyPoint;
		this.tags = tags;
		this.priority = priority;
		this.status = status;
		this.type = type;
	}


	public Integer getProject() { return project; }
    public void setProject(Integer project) { this.project = project; }

    public Integer getAssignee() { return assignee; }
    public void setAssignee(Integer assignee) { this.assignee = assignee; }

    public Integer getCreatedBy() { return createdBy; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }

    public LocalDate getCreatedOn() { return createdOn; }
    public void setCreatedOn(LocalDate createdOn) { this.createdOn = createdOn; }

    public LocalDate getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSprint() { return sprint; }
    public void setSprint(String sprint) { this.sprint = sprint; }

    public Integer getStoryPoint() { return storyPoint; }
    public void setStoryPoint(Integer storyPoint) { this.storyPoint = storyPoint; }

    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }


	@Override
	public String toString() {
		return "IssueResponseDTO [project=" + project + ", assignee=" + assignee + ", createdBy=" + createdBy
				+ ", createdOn=" + createdOn + ", lastUpdated=" + lastUpdated + ", summary=" + summary
				+ ", description=" + description + ", sprint=" + sprint + ", storyPoint=" + storyPoint + ", tags="
				+ tags + ", priority=" + priority + ", status=" + status + ", type=" + type + "]";
	}
    
    
}
