package com.example.project.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.project.dto.IssueResponseDTO;



@FeignClient(name = "issue-service", path = "/api/issues")
public interface IssueInterface {
	@GetMapping("/project/{projectId}")
	public List<IssueResponseDTO> getIssuesByProjectId(@PathVariable Integer projectId);
}
