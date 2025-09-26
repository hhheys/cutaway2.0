package com.hheys.PortfolioSite.dao;

import com.hheys.PortfolioSite.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExternalServiceRepository extends JpaRepository<ServiceEntity, Integer> {
}
