package com.hheys.PortfolioSite.service;

import com.hheys.PortfolioSite.dto.CreateProjectDto;
import com.hheys.PortfolioSite.dto.EditProjectDto;
import com.hheys.PortfolioSite.entity.ProjectEntity;
import com.hheys.PortfolioSite.handlers.exceptions.HTTPException;
import com.hheys.PortfolioSite.response.ProjectResponse;

import java.util.List;

public interface ProjectService {
    ProjectEntity findById(int id) throws HTTPException;
    List<ProjectResponse> findAll();
    ProjectResponse createProject(CreateProjectDto projectDto) throws HTTPException;
    ProjectResponse editProject(EditProjectDto projectDto) throws HTTPException;
    void deleteProject(int projectId) throws HTTPException;
}
