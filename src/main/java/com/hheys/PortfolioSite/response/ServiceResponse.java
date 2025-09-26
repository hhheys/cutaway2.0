package com.hheys.PortfolioSite.response;

import com.hheys.PortfolioSite.entity.ServiceEntity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ServiceResponse {
    private int id;
    private String name;
    private String imageFilename;

    public ServiceResponse(ServiceEntity service) {
        this.id = service.getId();
        this.name = service.getName();
        this.imageFilename = service.getImageFilename();
    }

}
