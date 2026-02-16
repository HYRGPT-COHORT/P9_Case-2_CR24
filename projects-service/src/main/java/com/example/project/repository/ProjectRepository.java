package com.example.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.project.entity.Project;

public interface ProjectRepository extends JpaRepository<Project,Integer>{

	Optional<Project> findByProjectName(String projectName);

	List<Project> findByProjectOwner(Integer projectOwner);

}
