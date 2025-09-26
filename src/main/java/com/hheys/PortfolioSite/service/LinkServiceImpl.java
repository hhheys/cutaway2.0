package com.hheys.PortfolioSite.service;

import com.hheys.PortfolioSite.dao.LinkRepository;
import com.hheys.PortfolioSite.dto.ProjectLinkDto;
import com.hheys.PortfolioSite.entity.ProjectEntity;
import com.hheys.PortfolioSite.entity.ProjectLinkEntity;
import com.hheys.PortfolioSite.entity.ServiceEntity;
import jakarta.transaction.Transactional;
import com.hheys.PortfolioSite.handlers.exceptions.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LinkServiceImpl implements LinkService {
    private final LinkRepository linkRepository;
    private final ExternalServiceImpl externalService;

    public LinkServiceImpl(
            LinkRepository linkRepository, ExternalServiceImpl externalService
    ) {
        this.linkRepository = linkRepository;
        this.externalService = externalService;
    }

    @Transactional
    public ProjectLinkEntity createLink(ProjectLinkDto linkDto) throws BadRequestException {
        ProjectLinkEntity linkEntity = new ProjectLinkEntity();
        ServiceEntity service = externalService.findById(linkDto.getService_id());
        linkEntity.setLink(linkDto.getLink());
        linkEntity.setService(service);

        return linkRepository.save(linkEntity);
    }

    @Transactional
    public ProjectLinkEntity createLink(ProjectLinkDto linkDto, ProjectEntity project) throws BadRequestException {
        ProjectLinkEntity linkEntity = new ProjectLinkEntity();
        ServiceEntity service = externalService.findById(linkDto.getService_id());
        linkEntity.setLink(linkDto.getLink());
        linkEntity.setProject(project);
        linkEntity.setService(service);

        return linkRepository.save(linkEntity);
    }

    @Transactional
    public List<ProjectLinkEntity> createLinksFromDtoList(List<ProjectLinkDto> links, ProjectEntity project) throws BadRequestException {
        ArrayList<ProjectLinkEntity> result = new ArrayList<>();
        for(ProjectLinkDto linkDto:links){
            result.add(createLink(linkDto, project));
//            try{
//                result.add(createLink(linkDto, project));
//            } catch (Exception e){
//                continue;
//            }
        }
        return result;
    }
}
