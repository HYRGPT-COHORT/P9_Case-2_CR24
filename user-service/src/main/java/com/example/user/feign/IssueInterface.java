package com.example.user.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.user.dto.IssueResponseDTO;


@FeignClient(name = "issue-service", path = "/api/issues")
public interface IssueInterface {
	@GetMapping("/assignee/{assigneeId}")
	public List<IssueResponseDTO> getIssuesByAssignId(@PathVariable Integer assigneeId);
}
