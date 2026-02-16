package com.example.issue.service;

import java.util.List;
import java.util.Optional;

import com.example.issue.dto.IssueRequestDTO;
import com.example.issue.entity.Issue;
import com.example.issue.exception.NegativeValueFound;
import com.example.issue.exception.NoIssueFoundException;

public interface IssueService {

	List<Issue> getAllIssues() throws NoIssueFoundException;

	Optional<Issue> createIssue(IssueRequestDTO issueRequestDTO);

	Optional<Issue> getIssueById(Integer id) throws NoIssueFoundException, NegativeValueFound;

	Optional<Issue> UpdateIssueById(Integer id, IssueRequestDTO issueRequestDTO) throws NoIssueFoundException, NegativeValueFound;

	List<Issue> getIssuesByProjectId(Integer projectId) throws NoIssueFoundException, NegativeValueFound;

	List<Issue> getIssuesByOwnerId(Integer ownerId) throws NoIssueFoundException, NegativeValueFound;

	List<Issue> getIssuesByAssignId(Integer assigneeId) throws NoIssueFoundException, NegativeValueFound;

}
