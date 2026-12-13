package com.sayan.erp_system.healthcheck.internal.controller;

import com.sayan.erp_system.healthcheck.internal.HealthCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthCheckController {

    @Autowired
    private HealthCheckService healthCheckService;

    @GetMapping("health-check")
    public String getHealth(){
        return healthCheckService.healthCheck();
    }
}
