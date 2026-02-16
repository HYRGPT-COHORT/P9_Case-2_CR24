package com.example.project.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project.dto.IssueResponseDTO;
import com.example.project.dto.ProjectRequestDTO;
import com.example.project.dto.ProjectResponseDTO;
import com.example.project.entity.Project;
import com.example.project.exception.DuplicateProjectException;
import com.example.project.exception.NegativeValueFound;
import com.example.project.exception.NoProjectFoundException;
import com.example.project.feign.IssueInterface;
import com.example.project.service.ProjectService;


@RestController
@RequestMapping("/api/projects")
public class ProjectController {
	
	ProjectService projectService;
	IssueInterface issueInterface;

	public ProjectController(ProjectService projectService, IssueInterface issueInterface) {
		super();
		this.projectService = projectService;
		this.issueInterface = issueInterface;
	}
	
	//1.Retrieve a list of all projects.
	@GetMapping
	public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() throws NoProjectFoundException {

	    List<Project> projects = projectService.getAllProjects();
	    
	    ModelMapper modelMapper = new ModelMapper();

	    List<ProjectResponseDTO> dtoList = projects.stream()
	            .map((Project project) -> modelMapper.map(project, ProjectResponseDTO.class))
	            .collect(Collectors.toList());

	    return ResponseEntity.ok(dtoList);
	}
	
	//2.Create a new project.
	@PostMapping("/add")
	 public ResponseEntity<?> createProject(@RequestBody ProjectRequestDTO project) throws DuplicateProjectException {
		 Optional<Project> p = projectService.createProject(project); 
		 
		 ModelMapper modelMapper = new ModelMapper();
		 
		 if(p.isPresent()) {
			 ProjectResponseDTO projectResponseDTO = modelMapper.map(p, ProjectResponseDTO.class);
			 return ResponseEntity.status(HttpStatus.CREATED).body(projectResponseDTO);
		 }
		
		 else {
			 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create project.");
		 }
		 
	 }
	
	//3.Retrieve details of a specific project by project ID.
	@GetMapping("/{projectId}")
	 public ResponseEntity<?> getProjectById(@PathVariable Integer projectId) throws NoProjectFoundException, NegativeValueFound{
		 Optional<Project> p = projectService.getProjectById(projectId);
		 
		 //if no product was found
		 if(p.isEmpty()) {
			 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No project found");
		 }
		 ModelMapper modelMapper = new ModelMapper();
		 
		 ProjectResponseDTO projectdto = modelMapper.map(p, ProjectResponseDTO.class);
		 
		 return ResponseEntity.status(HttpStatus.OK).body(projectdto);
	 }
	
	//4.Update details of a specific project by project ID.
	@PutMapping("/{projectId}")
	 public ResponseEntity<?> UpdateProjectById(@PathVariable Integer projectId, @RequestBody ProjectRequestDTO projectRequestDTO) throws NoProjectFoundException, NegativeValueFound{
		 Optional<Project> p = projectService.UpdateProjectById(projectId, projectRequestDTO);
		 
		 //if no product was found
		 if(p.isEmpty()) {
			 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No project found");
		 }
		 
		 ModelMapper modelMapper = new ModelMapper();
		 
		 ProjectResponseDTO projectResponseDTO =modelMapper.map(p, ProjectResponseDTO.class);
		 
		 return ResponseEntity.status(HttpStatus.OK).body(projectResponseDTO);
	 }
	
	//5.Delete a specific project by project ID.
	@DeleteMapping("/{projectId}")
	public ResponseEntity<?> deleteProject(@PathVariable Integer projectId) throws NoProjectFoundException, NegativeValueFound{
		if(projectService.deleteProject(projectId)) {
			return ResponseEntity.ok("Product with id : "+ projectId + " deleted successfully");
		} else {
			throw new NoProjectFoundException("Project cannot be deleted");
		}
	}
	
	//6.Retrieve issues within a specific project by project ID. – Inter service communication
    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectId(@PathVariable Integer projectId)
            throws NoProjectFoundException, NegativeValueFound {

        // validate project exists
        projectService.getProjectById(projectId); 

        List<IssueResponseDTO> issues = issueInterface.getIssuesByProjectId(projectId);
        return ResponseEntity.ok(issues);
    }
	
	
	
	//7.Retrieve issues within a specific project by project name. – Inter service communication
    @GetMapping("/projectName/{projectName}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectName(@PathVariable String projectName)
            throws NoProjectFoundException {

        Project project = projectService.getProjectByName(projectName);
        List<IssueResponseDTO> issues = issueInterface.getIssuesByProjectId(project.getId());

        return ResponseEntity.ok(issues);
    }
	
	
	
//	8.Retrieve projects owned by a specific user by owner ID.
	 @GetMapping("/owner/{ownerId}")
	 public List<ProjectResponseDTO> getProjectByOwnerId(@PathVariable Integer ownerId) throws NoProjectFoundException, NegativeValueFound{
		 List<Project> projects = projectService.getProjectByOwnerId(ownerId);
		 
		 //if no product was found
		 if(projects.isEmpty()) {
			 throw new NoProjectFoundException("No project with "+ ownerId + "owner is available.");
		 }
		 
		 ModelMapper modelMapper = new ModelMapper();
		 
		 return projects.stream()
		            .map(issue -> modelMapper.map(issue, ProjectResponseDTO.class))
		            .toList();
	 }
}
