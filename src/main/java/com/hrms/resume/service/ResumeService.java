package com.hrms.resume.service;

import com.hrms.resume.entity.Resume;
import com.hrms.resume.repository.ResumeRepository;
import com.hrms.resume.specification.ResumeSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    public List<Resume> findAll() {
        return resumeRepository.findAll();
    }

    public Page<Resume> findAll(Pageable pageable) {
        return resumeRepository.findAll(pageable);
    }

    public Optional<Resume> findById(Long id) {
        return resumeRepository.findById(id);
    }

    public Resume save(Resume resume) {
        return resumeRepository.save(resume);
    }

    public Resume update(Resume resume) {
        Optional<Resume> existingResume = resumeRepository.findById(resume.getId());
        if (existingResume.isPresent()) {
            return resumeRepository.save(resume);
        }
        throw new RuntimeException("简历不存在");
    }

    public void delete(Long id) {
        resumeRepository.deleteById(id);
    }

    public List<Resume> searchResumes(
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
        Specification<Resume> spec = ResumeSpecification.searchResumes(
                name, gender, education, major, expectedPosition, status,
                categoryId, minWorkExperience, maxWorkExperience, startDate, endDate
        );
        return resumeRepository.findAll(spec);
    }

    public Page<Resume> searchResumesWithPagination(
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
            LocalDate endDate,
            Pageable pageable
    ) {
        Specification<Resume> spec = ResumeSpecification.searchResumes(
                name, gender, education, major, expectedPosition, status,
                categoryId, minWorkExperience, maxWorkExperience, startDate, endDate
        );
        return resumeRepository.findAll(spec, pageable);
    }

    public List<Resume> findByStatus(String status) {
        return resumeRepository.findByStatus(status);
    }

    public List<Resume> findByCategoryId(Long categoryId) {
        return resumeRepository.findByCategoryId(categoryId);
    }

    public long countByStatus(String status) {
        return resumeRepository.countByStatus(status);
    }

    public long countByCategoryId(Long categoryId) {
        return resumeRepository.countByCategoryId(categoryId);
    }

    public long countAll() {
        return resumeRepository.count();
    }
}
