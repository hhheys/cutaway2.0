package com.hheys.PortfolioSite.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CreateProjectDto {

    @NotNull
    private String title;
    @NotNull
    private String description;
    @NotNull
    private int order;

    private List<ProjectLinkDto> links;

}
