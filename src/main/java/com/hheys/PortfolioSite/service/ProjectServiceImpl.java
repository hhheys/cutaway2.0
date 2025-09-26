package com.hheys.PortfolioSite.service;

import com.hheys.PortfolioSite.dao.ProjectRepository;
import com.hheys.PortfolioSite.dto.CreateProjectDto;
import com.hheys.PortfolioSite.dto.EditProjectDto;
import com.hheys.PortfolioSite.entity.ProjectEntity;
import com.hheys.PortfolioSite.entity.ProjectLinkEntity;
import com.hheys.PortfolioSite.handlers.exceptions.HTTPException;
import com.hheys.PortfolioSite.handlers.exceptions.NotFoundException;
import com.hheys.PortfolioSite.response.ProjectResponse;
import jakarta.transaction.Transactional;
import com.hheys.PortfolioSite.handlers.exceptions.BadRequestException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService{
    private final ProjectRepository projectRepository;
    private final LinkServiceImpl linkService;

    public ProjectServiceImpl(ProjectRepository projectRepository, LinkServiceImpl linkService) {
        this.projectRepository = projectRepository;
        this.linkService = linkService;
    }

    @Override
    @Transactional
    public ProjectEntity findById(int id) throws BadRequestException {
        Optional<ProjectEntity> project = projectRepository.findById(id);
        if (project.isPresent()){
            return project.get();
        }
        throw new NotFoundException("Project with id " + id + " not found");
    }

    @Override
    @Transactional
    public List<ProjectResponse> findAll(){
        return projectRepository.findAll().stream().map(ProjectResponse::new).toList();
    }

    @Override
    @Transactional
    public ProjectResponse createProject(CreateProjectDto projectDto) throws BadRequestException {
        ProjectEntity project = new ProjectEntity();
        project.setTitle(projectDto.getTitle());
        project.setDescription(projectDto.getDescription());
        project.setOrder(projectDto.getOrder());
        ProjectEntity saved = projectRepository.save(project);

        List<ProjectLinkEntity> links = linkService.createLinksFromDtoList(projectDto.getLinks(), saved);

        saved.setLinks(links);

        return new ProjectResponse(saved);
    }

    @Override
    @Transactional
    public ProjectResponse editProject(EditProjectDto projectDto) throws BadRequestException {
        ProjectEntity project = findById(projectDto.getId());
        if(projectDto.getTitle() != null){
            project.setTitle(projectDto.getTitle());
        }
        if(projectDto.getDescription() != null){
            project.setDescription(projectDto.getDescription());
        }
        if(projectDto.getOrder() != null){
            project.setOrder(projectDto.getOrder());
        }
        if(projectDto.getLinks() != null){
            List<ProjectLinkEntity> links = linkService.createLinksFromDtoList(projectDto.getLinks(), project);
            project.setLinks(links);
        }

        return new ProjectResponse(projectRepository.save(project));
    }

    @Override
    public void deleteProject(int projectId) throws HTTPException {
        try{
            projectRepository.deleteById(projectId);
        } catch (EmptyResultDataAccessException e){
            throw new NotFoundException("Project with id " + projectId + " not found");
        }
    }
}
