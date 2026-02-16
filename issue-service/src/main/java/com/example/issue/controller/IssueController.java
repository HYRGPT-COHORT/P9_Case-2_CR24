package com.example.issue.controller;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.issue.dto.IssueRequestDTO;
import com.example.issue.dto.IssueResponseDTO;
import com.example.issue.entity.Issue;
import com.example.issue.exception.NegativeValueFound;
import com.example.issue.exception.NoIssueFoundException;
import com.example.issue.service.IssueService;


@RestController
@RequestMapping("/api/issues")
public class IssueController {
	
	IssueService issueService;
	
	
	public IssueController(IssueService issueService) {
		super();
		this.issueService = issueService;
	}

	//1.Retrieve a list of all issues.
		@GetMapping
		 public ResponseEntity<?> getAllIssues() throws NoIssueFoundException{
			 List<Issue> p = issueService.getAllIssues();
			 
			 //if no product was found
			 if(p.isEmpty()) {
				 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No issues found");
			 }
			 
			 ModelMapper modelMapper = new ModelMapper();

			    List<IssueResponseDTO> issueList = p.stream()
			            .map((Issue issue) -> modelMapper.map(issue, IssueResponseDTO.class))
			            .collect(Collectors.toList());
			 
			 return ResponseEntity.status(HttpStatus.OK).body(issueList);
		 }
		
		//2.Create a new issue.
		@PostMapping("/add")
		 public ResponseEntity<?> createIssue(@RequestBody IssueRequestDTO issueRequestDTO) {
			 Optional<Issue> p = issueService.createIssue(issueRequestDTO); 
			 
			 ModelMapper modelMapper = new ModelMapper();
			 
			 if(p.isPresent()) {
				 IssueResponseDTO issueResponseDTO = modelMapper.map(p, IssueResponseDTO.class);
				 return ResponseEntity.status(HttpStatus.CREATED).body(issueResponseDTO);
			 }
			
			 else {
				 return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to create issue.");
			 }
			 
		 }
		
		//3.Retrieve details of a specific project by issue ID.
		@GetMapping("/{id}")
		 public ResponseEntity<?> getIssueById(@PathVariable Integer id) throws NoIssueFoundException, NegativeValueFound{
			 Optional<Issue> p = issueService.getIssueById(id);
			 
			 //if no product was found
			 if(p.isEmpty()) {
				 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No project found");
			 }
			 
			 ModelMapper modelMapper = new ModelMapper();
			 
			 IssueResponseDTO issuedto = modelMapper.map(p, IssueResponseDTO.class);
			 
			 return ResponseEntity.status(HttpStatus.OK).body(issuedto);
		 }
		
		//4.Update details of a specific issue by issue ID.
		@PutMapping("/{id}")
		 public ResponseEntity<?> UpdateIssueById(@PathVariable Integer id, @RequestBody IssueRequestDTO issueRequestDTO) throws NoIssueFoundException, NegativeValueFound{
			 Optional<Issue> p = issueService.UpdateIssueById(id, issueRequestDTO);
			 
			 //if no product was found
			 if(p.isEmpty()) {
				 return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No project found");
			 }
			 
			 ModelMapper modelMapper = new ModelMapper();
			 
			 IssueResponseDTO projectResponseDTO =modelMapper.map(p, IssueResponseDTO.class);
			 
			 return ResponseEntity.status(HttpStatus.OK).body(projectResponseDTO);
		 }
		
		//5.Retrieve issues within a specific project by ID.
		@GetMapping("/project/{projectId}")
		public List<IssueResponseDTO> getIssuesByProjectId(@PathVariable Integer projectId) throws NoIssueFoundException, NegativeValueFound{
			 List<Issue> issues = issueService.getIssuesByProjectId(projectId);
	 
			 //if no product was found
			 if(issues.isEmpty()) {
				 throw new NoIssueFoundException("No issue with productid "+projectId+ " available");
			 }
			 
			 ModelMapper modelMapper = new ModelMapper();
			 
			 return issues.stream()
			            .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
			            .toList();
			 
		 }
		
		//6.Retrieve issues owned by a specific user by owner –Inter service communication ID.
		@GetMapping("/owner/{ownerId}")
		public List<IssueResponseDTO> getIssuesByOwnerId(@PathVariable Integer ownerId) throws NoIssueFoundException, NegativeValueFound{
			 List<Issue> issues = issueService.getIssuesByOwnerId(ownerId);
	 
			 //if no product was found
			 if(issues.isEmpty()) {
				 throw new NoIssueFoundException("No issue with productid "+ownerId+ " available");
			 }
			 
			 ModelMapper modelMapper = new ModelMapper();
			 
			 return issues.stream()
			            .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
			            .toList();
			 
		 }
		
		
		//7.Retrieve issues assigned to a specific user by – Inter service communication assignee ID.
		@GetMapping("/assignee/{assigneeId}")
		public List<IssueResponseDTO> getIssuesByAssignId(@PathVariable Integer assigneeId) throws NoIssueFoundException, NegativeValueFound{
			 List<Issue> issues = issueService.getIssuesByAssignId(assigneeId);
	 
			 //if no product was found
			 if(issues.isEmpty()) {
				 throw new NoIssueFoundException("No issue with productid "+assigneeId+ " available");
			 }
			 
			 ModelMapper modelMapper = new ModelMapper();
			 
			 return issues.stream()
			            .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
			            .toList();
			 
		 }
		
		
}
