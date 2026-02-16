package com.example.project.service;

import java.util.List;
import java.util.Optional;

import com.example.project.dto.ProjectRequestDTO;
import com.example.project.entity.Project;
import com.example.project.exception.DuplicateProjectException;
import com.example.project.exception.NegativeValueFound;
import com.example.project.exception.NoProjectFoundException;

public interface ProjectService {

	List<Project> getAllProjects() throws NoProjectFoundException;
	Optional<Project> createProject(ProjectRequestDTO project) throws DuplicateProjectException;
	Optional<Project> getProjectById(Integer projectId) throws NoProjectFoundException, NegativeValueFound;
	Optional<Project> UpdateProjectById(Integer projectId, ProjectRequestDTO projectRequestDTO) throws NoProjectFoundException, NegativeValueFound;
	boolean deleteProject(Integer projectId) throws NegativeValueFound;
	Project getProjectByName(String projectName) throws NoProjectFoundException;
	List<Project> getProjectByOwnerId(Integer ownerId) throws NoProjectFoundException, NegativeValueFound;

}
