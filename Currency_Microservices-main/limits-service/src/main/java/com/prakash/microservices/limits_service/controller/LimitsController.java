package com.prakash.microservices.limits_service.controller;

import com.prakash.microservices.limits_service.Configuration.Configuration;
import com.prakash.microservices.limits_service.entity.Limits;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LimitsController {

    @Autowired
    private Configuration configuration;


    public LimitsController(Configuration configuration) {
        this.configuration = configuration;
    }
    @GetMapping("/limits")
    public Limits print()
    {
        return new Limits(configuration.getMinimum(), configuration.getMaximum());
//        return new Limits(1,1000);
    }
}
