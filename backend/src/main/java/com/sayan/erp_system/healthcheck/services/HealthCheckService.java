package com.sayan.erp_system.healthcheck.services;

import org.springframework.stereotype.Service;

@Service
public class HealthCheckService {

    public String healthCheck(){
        return "ERP API is running";
    }
}
