package com.example.issue.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.example.issue.dto.IssueRequestDTO;
import com.example.issue.entity.Issue;
import com.example.issue.exception.NegativeValueFound;
import com.example.issue.exception.NoIssueFoundException;
import com.example.issue.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {
	
	IssueRepository issueRepository;
	
	

	public IssueServiceImpl(IssueRepository issueRepository) {
		super();
		this.issueRepository = issueRepository;
	}

	@Override
	public List<Issue> getAllIssues() throws NoIssueFoundException {
		if(issueRepository.findAll()==null) {
			throw new NoIssueFoundException("No product was found in the database.");
		}
		return issueRepository.findAll();
	}

	@Override
	public Optional<Issue> createIssue(IssueRequestDTO issueRequestDTO) {
		Issue issue= new ModelMapper().map(issueRequestDTO, Issue.class);
		
		Issue createdissue = issueRepository.save(issue);
		
		return Optional.of(createdissue);
	
	}

	@Override
	public Optional<Issue> getIssueById(Integer id) throws NoIssueFoundException, NegativeValueFound {
		
		if (id == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (id <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		Optional<Issue> p = issueRepository.findById(id);
		if(p.isPresent())
		{
			return p;
		}
		else {
			throw new NoIssueFoundException("No Issue with this id");
		}
	}

	@Override
	public Optional<Issue> UpdateIssueById(Integer id, IssueRequestDTO issueRequestDTO) throws NoIssueFoundException, NegativeValueFound {
		
		if (id == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (id <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		Optional<Issue> issue = issueRepository.findById(id);
		if(!issue.isPresent()) {
			throw new NoIssueFoundException("No Issue with the given id : " + id);
		}
		
		Issue existing = issue.get();
		
		ModelMapper mapper = new ModelMapper();
	    mapper.map(issueRequestDTO, existing); 
	    
	    Issue updatedissue = issueRepository.save(existing);
		
		return Optional.of(updatedissue);
		
	}

	@Override
	public List<Issue> getIssuesByProjectId(Integer projectId) throws NoIssueFoundException, NegativeValueFound {
		
		if (projectId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (projectId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		List<Issue> issues = issueRepository.findByProject(projectId);

	    if (issues.isEmpty()) {
	        throw new NoIssueFoundException("No issue with projectId " + projectId + " available");
	    }

	    return issues;
	}

	@Override
	public List<Issue> getIssuesByOwnerId(Integer ownerId) throws NoIssueFoundException, NegativeValueFound {
		
		if (ownerId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (ownerId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		List<Issue> issues = issueRepository.findByCreatedBy(ownerId);

	    if (issues.isEmpty()) {
	        throw new NoIssueFoundException("No issue with projectId " + ownerId + " available");
	    }

	    return issues;
	}

	@Override
	public List<Issue> getIssuesByAssignId(Integer assigneeId) throws NoIssueFoundException, NegativeValueFound {
		
		if (assigneeId == null) {
	        throw new NegativeValueFound("User Id cannot be null.");
	    }
	    if (assigneeId <= 0) {
	        throw new NegativeValueFound("User Id cannot be negative or zero.");
	    }
		List<Issue> issues = issueRepository.findByAssignee(assigneeId);

	    if (issues.isEmpty()) {
	        throw new NoIssueFoundException("No issue with projectId " + assigneeId + " available");
	    }

	    return issues;
	}

}
