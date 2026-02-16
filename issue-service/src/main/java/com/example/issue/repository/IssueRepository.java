package com.example.issue.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.issue.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer>{

	List<Issue> findByProject(Integer project);

	List<Issue> findByCreatedBy(Integer createdBy);

	List<Issue> findByAssignee(Integer assignee);

}
