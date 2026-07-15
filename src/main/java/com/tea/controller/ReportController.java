package com.tea.controller;

import com.tea.dto.ReportDTO;
import com.tea.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/report")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/daily")
    public ReportDTO getDailyReport(@RequestParam String date) {
        return reportService.getDailyReport(LocalDate.parse(date));
    }

    @GetMapping("/monthly")
    public ReportDTO getMonthlyReport(@RequestParam String month) {
        return reportService.getMonthlyReport(month);
    }
}