package com.hrms.resume.repository;

import com.hrms.resume.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long>, JpaSpecificationExecutor<Resume> {
    
    List<Resume> findByStatus(String status);
    
    List<Resume> findByCategoryId(Long categoryId);
    
    long countByStatus(String status);
    
    long countByCategoryId(Long categoryId);
}
