package com.hrms.resume.repository;

import com.hrms.resume.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long>, JpaSpecificationExecutor<Resume> {

    List<Resume> findByStatus(String status);

    List<Resume> findByCategoryId(Long categoryId);

    long countByStatus(String status);

    long countByCategoryId(Long categoryId);

    @Query("SELECT r.education, COUNT(r) FROM Resume r WHERE r.education IS NOT NULL GROUP BY r.education")
    List<Object[]> countByEducationGroup();

    @Query("SELECT r.gender, COUNT(r) FROM Resume r WHERE r.gender IS NOT NULL GROUP BY r.gender")
    List<Object[]> countByGenderGroup();

    @Query("SELECT COUNT(r) FROM Resume r WHERE r.workExperienceYears IS NOT NULL AND r.workExperienceYears <= :maxYears")
    long countByWorkExperienceYearsLessThanEqual(@Param("maxYears") Integer maxYears);

    @Query("SELECT COUNT(r) FROM Resume r WHERE r.workExperienceYears IS NOT NULL AND r.workExperienceYears > :minYears AND r.workExperienceYears <= :maxYears")
    long countByWorkExperienceYearsBetween(@Param("minYears") Integer minYears, @Param("maxYears") Integer maxYears);

    @Query("SELECT COUNT(r) FROM Resume r WHERE r.workExperienceYears IS NOT NULL AND r.workExperienceYears > :minYears")
    long countByWorkExperienceYearsGreaterThan(@Param("minYears") Integer minYears);

    @Query("SELECT COUNT(r) FROM Resume r WHERE r.createdAt >= :startDate AND r.createdAt < :endDate")
    long countByCreatedAtBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    List<Resume> findByCreatedAtAfter(LocalDateTime startDate);
}
