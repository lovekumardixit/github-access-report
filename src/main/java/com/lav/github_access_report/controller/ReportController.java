package com.lav.github_access_report.controller;

import com.lav.github_access_report.dto.AccessReportDto;
import com.lav.github_access_report.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Reports", description = "Report operations")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @Operation(summary = "Generate GitHub Access Report")
    @GetMapping("/report")
    public AccessReportDto getReport(@Parameter(description = "Organization name", required = true) @RequestParam String organization) {
        return reportService.generateReport(organization);
    }
}