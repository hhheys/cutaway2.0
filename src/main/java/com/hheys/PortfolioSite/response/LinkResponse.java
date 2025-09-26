package com.hheys.PortfolioSite.response;

import com.hheys.PortfolioSite.entity.ProjectLinkEntity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class LinkResponse {
    private int id;
    private String link;
    private int projectId;
    private ServiceResponse service;

    public LinkResponse(ProjectLinkEntity linkEntity) {
        this.id = linkEntity.getId();
        this.link = linkEntity.getLink();
        this.projectId = linkEntity.getProject().getId();
        this.service = new ServiceResponse(linkEntity.getService());
    }

}
