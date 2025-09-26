package com.hheys.PortfolioSite.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "link_project")
public class ProjectLinkEntity {
    @Id
    private int id;

    @Column(name = "link")
    private String link;

    @ManyToOne()
    @JoinColumn(name = "project_id")
    private ProjectEntity project;

    @OneToOne()
    @JoinColumn(name = "service_id")
    private ServiceEntity service;

}
