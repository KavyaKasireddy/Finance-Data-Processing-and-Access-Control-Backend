package com.zorvyn.finance.controller;

import com.zorvyn.finance.dto.DBSummary;
import com.zorvyn.finance.service.DBService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DBService dashboardService;

    public DashboardController(DBService dashboardService) {
        this.dashboardService = dashboardService;
    }

    
    @GetMapping("/summarydashboard")
    public DBSummary getSummary() {
        return dashboardService.getDashboardSummary();
    }
}
