package com.hheys.PortfolioSite.response;

import com.hheys.PortfolioSite.entity.ProjectEntity;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Data
@Getter
public class ProjectResponse {
    private int id;
    private final String title;
    private String description;
    private int order;
    private List<LinkResponse> links;

    public ProjectResponse(ProjectEntity projectEntity) {
        this.id = projectEntity.getId();
        this.title = projectEntity.getTitle();
        this.description = projectEntity.getDescription();
        this.order = projectEntity.getOrder();

         this.links = projectEntity.getLinks().stream()
                 .map(LinkResponse::new)
                 .toList();
    }

}
