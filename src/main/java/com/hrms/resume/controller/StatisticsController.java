package com.hrms.resume.controller;

import com.hrms.resume.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/statistics")
@CrossOrigin(origins = "*")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @GetMapping("/overall")
    public ResponseEntity<Map<String, Object>> getOverallStatistics() {
        Map<String, Object> stats = statisticsService.getOverallStatistics();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/education")
    public ResponseEntity<Map<String, Object>> getEducationStatistics() {
        Map<String, Object> stats = statisticsService.getEducationStatistics();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/experience")
    public ResponseEntity<Map<String, Object>> getExperienceStatistics() {
        Map<String, Object> stats = statisticsService.getExperienceStatistics();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/gender")
    public ResponseEntity<Map<String, Object>> getGenderStatistics() {
        Map<String, Object> stats = statisticsService.getGenderStatistics();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/monthly")
    public ResponseEntity<Map<String, Object>> getMonthlyStatistics(
            @RequestParam(defaultValue = "6") int months
    ) {
        Map<String, Object> stats = statisticsService.getMonthlyStatistics(months);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllStatistics() {
        Map<String, Object> stats = statisticsService.getAllStatistics();
        return ResponseEntity.ok(stats);
    }
}
