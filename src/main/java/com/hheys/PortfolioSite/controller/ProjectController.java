package com.hheys.PortfolioSite.controller;

import com.hheys.PortfolioSite.dto.CreateProjectDto;
import com.hheys.PortfolioSite.dto.EditProjectDto;
import com.hheys.PortfolioSite.handlers.exceptions.HTTPException;
import com.hheys.PortfolioSite.response.ProjectResponse;
import com.hheys.PortfolioSite.service.ProjectServiceImpl;
import com.hheys.PortfolioSite.handlers.exceptions.BadRequestException;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(value = "/projects", produces = MediaType.APPLICATION_JSON_VALUE)
@RestController()
public class ProjectController {

    private final ProjectServiceImpl projectService;

    public ProjectController(ProjectServiceImpl projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/{id}")
    public ProjectResponse getProjectById(@PathVariable int id) throws BadRequestException {
        return new ProjectResponse(projectService.findById(id));
    }

    @GetMapping("/")
    public List<ProjectResponse> getAllProjects(){
        return projectService.findAll();
    }

    @PostMapping("/create")
    public ProjectResponse createProject(@Valid @RequestBody CreateProjectDto projectDto) throws HTTPException{
        return projectService.createProject(projectDto);
    }

    @PatchMapping("/edit")
    public ProjectResponse editProject(@RequestBody EditProjectDto projectDto) throws HTTPException{
        return projectService.editProject(projectDto);
    }

    @DeleteMapping("/delete/{projectId}")
    public void deleteProject(@PathVariable int projectId) throws HTTPException {
        projectService.deleteProject(projectId);
    }

}
