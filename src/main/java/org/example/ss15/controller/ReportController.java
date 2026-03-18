package org.example.ss15.controller;

import lombok.RequiredArgsConstructor;
import org.example.ss15.service.ReportService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // ADMIN xem báo cáo doanh thu
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/revenue")
    public BigDecimal revenue(@RequestParam String type) {

        return reportService.revenueReport();
    }

}
