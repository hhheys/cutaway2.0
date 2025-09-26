package com.hheys.PortfolioSite.dao;

import com.hheys.PortfolioSite.entity.ProjectLinkEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LinkRepository extends JpaRepository<ProjectLinkEntity, Integer> {
}
