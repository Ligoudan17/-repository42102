package com.hrms.resume.service;

import com.hrms.resume.constant.ResumeConstants;
import com.hrms.resume.entity.Category;
import com.hrms.resume.entity.Resume;
import com.hrms.resume.repository.CategoryRepository;
import com.hrms.resume.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class StatisticsService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private static final DateTimeFormatter MONTH_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM");

    public Map<String, Object> getOverallStatistics() {
        Map<String, Object> stats = new HashMap<>();

        long totalResumes = resumeRepository.count();
        stats.put("totalResumes", totalResumes);

        Map<String, Long> statusCounts = new LinkedHashMap<>();
        for (String status : ResumeConstants.ALL_STATUSES) {
            statusCounts.put(status, resumeRepository.countByStatus(status));
        }
        stats.put("statusDistribution", statusCounts);

        List<Category> categories = categoryRepository.findAll();
        Map<String, Long> categoryCounts = new LinkedHashMap<>();
        for (Category category : categories) {
            categoryCounts.put(category.getName(), resumeRepository.countByCategoryId(category.getId()));
        }
        stats.put("categoryDistribution", categoryCounts);

        return stats;
    }

    public Map<String, Object> getEducationStatistics() {
        Map<String, Object> stats = new HashMap<>();

        List<Object[]> results = resumeRepository.countByEducationGroup();
        Map<String, Long> educationCounts = new LinkedHashMap<>();

        for (String education : ResumeConstants.ALL_EDUCATIONS) {
            educationCounts.put(education, 0L);
        }

        for (Object[] result : results) {
            if (result != null && result.length >= 2) {
                String education = (String) result[0];
                Long count = ((Number) result[1]).longValue();
                if (education != null && !education.isEmpty()) {
                    educationCounts.put(education, count);
                }
            }
        }

        stats.put("educationDistribution", educationCounts);
        return stats;
    }

    public Map<String, Object> getExperienceStatistics() {
        Map<String, Object> stats = new HashMap<>();

        Map<String, Long> experienceGroups = new LinkedHashMap<>();
        for (String group : ResumeConstants.ALL_EXPERIENCE_GROUPS) {
            experienceGroups.put(group, 0L);
        }

        try {
            long group0_1 = resumeRepository.countByWorkExperienceYearsLessThanEqual(
                    ResumeConstants.EXPERIENCE_0_1_MAX);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_0_1, group0_1);

            long group1_3 = resumeRepository.countByWorkExperienceYearsBetween(
                    ResumeConstants.EXPERIENCE_0_1_MAX, ResumeConstants.EXPERIENCE_1_3_MAX);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_1_3, group1_3);

            long group3_5 = resumeRepository.countByWorkExperienceYearsBetween(
                    ResumeConstants.EXPERIENCE_1_3_MAX, ResumeConstants.EXPERIENCE_3_5_MAX);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_3_5, group3_5);

            long group5_10 = resumeRepository.countByWorkExperienceYearsBetween(
                    ResumeConstants.EXPERIENCE_3_5_MAX, ResumeConstants.EXPERIENCE_5_10_MAX);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_5_10, group5_10);

            long group10Plus = resumeRepository.countByWorkExperienceYearsGreaterThan(
                    ResumeConstants.EXPERIENCE_5_10_MAX);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_10_PLUS, group10Plus);

        } catch (Exception e) {
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_0_1, 0L);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_1_3, 0L);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_3_5, 0L);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_5_10, 0L);
            experienceGroups.put(ResumeConstants.EXPERIENCE_GROUP_10_PLUS, 0L);
        }

        stats.put("experienceDistribution", experienceGroups);
        return stats;
    }

    public Map<String, Object> getGenderStatistics() {
        Map<String, Object> stats = new HashMap<>();

        List<Object[]> results = resumeRepository.countByGenderGroup();
        Map<String, Long> genderCounts = new LinkedHashMap<>();

        genderCounts.put(ResumeConstants.GENDER_MALE, 0L);
        genderCounts.put(ResumeConstants.GENDER_FEMALE, 0L);

        for (Object[] result : results) {
            if (result != null && result.length >= 2) {
                String gender = (String) result[0];
                Long count = ((Number) result[1]).longValue();
                if (gender != null && !gender.isEmpty()) {
                    if (ResumeConstants.GENDER_MALE.equals(gender)) {
                        genderCounts.put(ResumeConstants.GENDER_MALE, count);
                    } else if (ResumeConstants.GENDER_FEMALE.equals(gender)) {
                        genderCounts.put(ResumeConstants.GENDER_FEMALE, count);
                    }
                }
            }
        }

        stats.put("genderDistribution", genderCounts);
        return stats;
    }

    public Map<String, Object> getMonthlyStatistics(int months) {
        Map<String, Object> stats = new HashMap<>();

        YearMonth currentMonth = YearMonth.now();

        Map<String, Long> monthlyCounts = new LinkedHashMap<>();

        for (int i = months - 1; i >= 0; i--) {
            YearMonth month = currentMonth.minusMonths(i);
            String monthKey = month.format(MONTH_FORMATTER);
            monthlyCounts.put(monthKey, 0L);
        }

        LocalDateTime startDate = currentMonth.minusMonths(months - 1)
                .atDay(1)
                .atStartOfDay();

        try {
            List<Resume> resumes = resumeRepository.findByCreatedAtAfter(startDate);

            for (Resume resume : resumes) {
                LocalDateTime createdAt = resume.getCreatedAt();
                if (createdAt == null) {
                    continue;
                }

                YearMonth resumeMonth = YearMonth.from(createdAt);
                String monthKey = resumeMonth.format(MONTH_FORMATTER);

                if (monthlyCounts.containsKey(monthKey)) {
                    monthlyCounts.put(monthKey, monthlyCounts.get(monthKey) + 1);
                }
            }
        } catch (Exception e) {
            for (String month : monthlyCounts.keySet()) {
                monthlyCounts.put(month, 0L);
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
        allStats.put("monthly", getMonthlyStatistics(ResumeConstants.DEFAULT_STATISTICS_MONTHS));
        return allStats;
    }
}
