package com.hrms.resume.specification;

import com.hrms.resume.entity.Resume;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ResumeSpecification {

    public static Specification<Resume> searchResumes(
            String name,
            String gender,
            String education,
            String major,
            String expectedPosition,
            String status,
            Long categoryId,
            Integer minWorkExperience,
            Integer maxWorkExperience,
            LocalDate startDate,
            LocalDate endDate
    ) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (name != null && !name.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                ));
            }

            if (gender != null && !gender.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("gender"), gender));
            }

            if (education != null && !education.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("education"), education));
            }

            if (major != null && !major.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("major")),
                        "%" + major.toLowerCase() + "%"
                ));
            }

            if (expectedPosition != null && !expectedPosition.isEmpty()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("expectedPosition")),
                        "%" + expectedPosition.toLowerCase() + "%"
                ));
            }

            if (status != null && !status.isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("status"), status));
            }

            if (categoryId != null) {
                predicates.add(criteriaBuilder.equal(root.get("category").get("id"), categoryId));
            }

            if (minWorkExperience != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("workExperienceYears"), minWorkExperience
                ));
            }

            if (maxWorkExperience != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("workExperienceYears"), maxWorkExperience
                ));
            }

            if (startDate != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("createdAt").as(LocalDate.class), startDate
                ));
            }

            if (endDate != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("createdAt").as(LocalDate.class), endDate
                ));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
