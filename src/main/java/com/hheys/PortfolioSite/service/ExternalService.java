package com.hheys.PortfolioSite.service;

import com.hheys.PortfolioSite.entity.ServiceEntity;
import org.apache.coyote.BadRequestException;

public interface ExternalService {
    ServiceEntity findById(int id) throws BadRequestException, com.hheys.PortfolioSite.handlers.exceptions.BadRequestException;
}
