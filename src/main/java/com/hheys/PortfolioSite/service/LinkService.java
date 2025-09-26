package com.hheys.PortfolioSite.service;

import com.hheys.PortfolioSite.dto.ProjectLinkDto;
import com.hheys.PortfolioSite.entity.ProjectLinkEntity;
import com.hheys.PortfolioSite.handlers.exceptions.BadRequestException;

public interface LinkService {
    ProjectLinkEntity createLink(ProjectLinkDto linkDto) throws BadRequestException;
}
