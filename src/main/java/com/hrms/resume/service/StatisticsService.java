package com.hrms.resume.service;

import com.hrms.resume.entity.Category;
import com.hrms.resume.entity.Resume;
import com.hrms.resume.repository.CategoryRepository;
import com.hrms.resume.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public Map<String, Object> getOverallStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        long totalResumes = resumeRepository.count();
        stats.put("totalResumes", totalResumes);
        
        List<String> statuses = Arrays.asList("待审核", "已通过", "已拒绝", "已面试");
        Map<String, Long> statusCounts = new HashMap<>();
        for (String status : statuses) {
            statusCounts.put(status, resumeRepository.countByStatus(status));
        }
        stats.put("statusDistribution", statusCounts);
        
        List<Category> categories = categoryRepository.findAll();
        Map<String, Long> categoryCounts = new HashMap<>();
        for (Category category : categories) {
            categoryCounts.put(category.getName(), resumeRepository.countByCategoryId(category.getId()));
        }
        stats.put("categoryDistribution", categoryCounts);
        
        return stats;
    }

    public Map<String, Object> getEducationStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<Resume> resumes = resumeRepository.findAll();
        
        Map<String, Long> educationCounts = resumes.stream()
                .filter(r -> r.getEducation() != null && !r.getEducation().isEmpty())
                .collect(Collectors.groupingBy(
                        Resume::getEducation,
                        Collectors.counting()
                ));
        stats.put("educationDistribution", educationCounts);
        
        return stats;
    }

    public Map<String, Object> getExperienceStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<Resume> resumes = resumeRepository.findAll();
        
        Map<String, Long> experienceGroups = new LinkedHashMap<>();
        experienceGroups.put("0-1年", 0L);
        experienceGroups.put("1-3年", 0L);
        experienceGroups.put("3-5年", 0L);
        experienceGroups.put("5-10年", 0L);
        experienceGroups.put("10年以上", 0L);
        
        for (Resume resume : resumes) {
            Integer years = resume.getWorkExperienceYears();
            if (years == null) continue;
            
            if (years <= 1) {
                experienceGroups.put("0-1年", experienceGroups.get("0-1年") + 1);
            } else if (years <= 3) {
                experienceGroups.put("1-3年", experienceGroups.get("1-3年") + 1);
            } else if (years <= 5) {
                experienceGroups.put("3-5年", experienceGroups.get("3-5年") + 1);
            } else if (years <= 10) {
                experienceGroups.put("5-10年", experienceGroups.get("5-10年") + 1);
            } else {
                experienceGroups.put("10年以上", experienceGroups.get("10年以上") + 1);
            }
        }
        
        stats.put("experienceDistribution", experienceGroups);
        return stats;
    }

    public Map<String, Object> getGenderStatistics() {
        Map<String, Object> stats = new HashMap<>();
        List<Resume> resumes = resumeRepository.findAll();
        
        Map<String, Long> genderCounts = resumes.stream()
                .filter(r -> r.getGender() != null && !r.getGender().isEmpty())
                .collect(Collectors.groupingBy(
                        Resume::getGender,
                        Collectors.counting()
                ));
        stats.put("genderDistribution", genderCounts);
        
        return stats;
    }

    public Map<String, Object> getMonthlyStatistics(int months) {
        Map<String, Object> stats = new HashMap<>();
        List<Resume> resumes = resumeRepository.findAll();
        
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startDate = now.minusMonths(months);
        
        Map<String, Long> monthlyCounts = new LinkedHashMap<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");
        
        for (int i = months - 1; i >= 0; i--) {
            LocalDateTime monthDate = now.minusMonths(i);
            String monthKey = monthDate.format(formatter);
            monthlyCounts.put(monthKey, 0L);
        }
        
        for (Resume resume : resumes) {
            LocalDateTime created = resume.getCreatedAt();
            if (created != null && created.isAfter(startDate)) {
                String monthKey = created.format(formatter);
                if (monthlyCounts.containsKey(monthKey)) {
                    monthlyCounts.put(monthKey, monthlyCounts.get(monthKey) + 1);
                }
            }
        }
        
        stats.put("monthlyDistribution", monthlyCounts);
        return stats;
    }

    public Map<String, Object> getAllStatistics() {
        Map<String, Object> allStats = new HashMap<>();
        allStats.put("overall", getOverallStatistics());
        allStats.put("education", getEducationStatistics());
        allStats.put("experience", getExperienceStatistics());
        allStats.put("gender", getGenderStatistics());
        allStats.put("monthly", getMonthlyStatistics(6));
        return allStats;
    }
}
