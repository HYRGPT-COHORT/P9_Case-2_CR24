package com.example.project.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.project.dto.ProjectRequestDTO;
import com.example.project.entity.Project;
import com.example.project.exception.DuplicateProjectException;
import com.example.project.exception.NegativeValueFound;
import com.example.project.exception.NoProjectFoundException;
import com.example.project.repository.ProjectRepository;



@Service
public class ProjectServiceImpl implements ProjectService {
	
	ProjectRepository projectRepository;
	

	public ProjectServiceImpl(ProjectRepository projectRepository) {
		super();
		this.projectRepository = projectRepository;
	}



	@Override
	public List<Project> getAllProjects() throws NoProjectFoundException{
		if(projectRepository.findAll()==null) {
			throw new NoProjectFoundException("No product was found in the database.");
		}
		return projectRepository.findAll();
	}


	@Override
	public Optional<Project> createProject(ProjectRequestDTO projectRequestDTO) throws DuplicateProjectException {
		
		Project project= new ModelMapper().map(projectRequestDTO, Project.class);
		
			if(projectRepository.findByProjectName(project.getProjectName()).isPresent()) {
				throw new DuplicateProjectException("Duplicate entry of project");
			
		}
		
		Project p = projectRepository.save(project);
		return Optional.of(p);
	}



	@Override
	public Optional<Project> getProjectById(Integer projectId) throws NoProjectFoundException, NegativeValueFound {
		
		if (projectId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (projectId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		Optional<Project> p = projectRepository.findById(projectId);
		if(p.isPresent())
		{
			return p;
		}
		else {
			throw new NoProjectFoundException("No Project with this id");
		}
	}



	@Override
	public Optional<Project> UpdateProjectById(Integer projectId, ProjectRequestDTO projectRequestDTO) throws NoProjectFoundException, NegativeValueFound {
		
		if (projectId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (projectId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		Optional<Project> op = projectRepository.findById(projectId);
		if(!op.isPresent())
		{
			throw new NoProjectFoundException("No product with the ID : "+projectId + "present");
		}
		
		Project project = op.get();
		
		project.setProjectName(projectRequestDTO.getProjectName());
		project.setStartDate(projectRequestDTO.getStartDate());
		project.setEndDate(projectRequestDTO.getEndDate());
		
		Project updatedproject = projectRepository.save(project);
		
		return Optional.of(updatedproject);
		
	}



	@Override
	public boolean deleteProject(Integer projectId) throws NegativeValueFound{
		
		if (projectId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (projectId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		Optional<Project> existingProduct = projectRepository.findById(projectId);
		if(existingProduct.isPresent()) {
			projectRepository.deleteById(projectId);
			return true;
		}else {
			return false;
		}
	}
	
	public Project getProjectByName(String projectName) throws NoProjectFoundException {
	    return projectRepository.findByProjectName(projectName)
	            .orElseThrow(() -> new NoProjectFoundException("No project with name: " + projectName));
	}



	@Override
	public List<Project> getProjectByOwnerId(Integer ownerId) throws NoProjectFoundException,NegativeValueFound {
		
		if (ownerId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (ownerId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		List<Project> projects = projectRepository.findByProjectOwner(ownerId);
		
		if(projects.isEmpty()) {
			throw new NoProjectFoundException("No Project with OwnerId: " + ownerId);
		}
		
		return projects;
	}

}
