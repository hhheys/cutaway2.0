package com.hheys.PortfolioSite.service;

import com.hheys.PortfolioSite.dao.ExternalServiceRepository;
import com.hheys.PortfolioSite.entity.ServiceEntity;
import com.hheys.PortfolioSite.handlers.exceptions.BadRequestException;
import com.hheys.PortfolioSite.handlers.exceptions.NotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExternalServiceImpl implements ExternalService {
    private final ExternalServiceRepository serviceRepository;

    public ExternalServiceImpl(
            ExternalServiceRepository serviceRepository
    ) {
        this.serviceRepository = serviceRepository;
    }


    @Override
    @Transactional
    public ServiceEntity findById(int id) throws BadRequestException {
        Optional<ServiceEntity> service = serviceRepository.findById(id);
        if (service.isPresent()){
            return service.get();
        }
        throw new NotFoundException("Service with id " + id + " not found.");
    }
}
