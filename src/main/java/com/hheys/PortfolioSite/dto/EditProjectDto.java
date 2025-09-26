package com.hheys.PortfolioSite.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Builder
@Getter
@Setter
public class EditProjectDto {
    @NotNull
    @Getter
    @Setter
    private Integer id;
    @Null
    private String title;
    @Null
    private String description;
    @Null
    private Integer order;

    @Null
    private List<ProjectLinkDto> links;

}
