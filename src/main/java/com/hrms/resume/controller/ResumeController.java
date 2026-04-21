package com.hrms.resume.controller;

import com.hrms.resume.entity.Resume;
import com.hrms.resume.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/resumes")
@CrossOrigin(origins = "*")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping
    public List<Resume> getAllResumes() {
        return resumeService.findAll();
    }

    @GetMapping("/page")
    public Page<Resume> getResumesWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") 
                ? Sort.by(sortBy).ascending() 
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return resumeService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resume> getResumeById(@PathVariable Long id) {
        Optional<Resume> resume = resumeService.findById(id);
        return resume.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Resume> createResume(@RequestBody Resume resume) {
        Resume savedResume = resumeService.save(resume);
        return ResponseEntity.ok(savedResume);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resume> updateResume(@PathVariable Long id, @RequestBody Resume resume) {
        resume.setId(id);
        try {
            Resume updatedResume = resumeService.update(resume);
            return ResponseEntity.ok(updatedResume);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResume(@PathVariable Long id) {
        resumeService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public List<Resume> searchResumes(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String education,
            @RequestParam(required = false) String major,
            @RequestParam(required = false) String expectedPosition,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer minWorkExperience,
            @RequestParam(required = false) Integer maxWorkExperience,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        return resumeService.searchResumes(
                name, gender, education, major, expectedPosition, status,
                categoryId, minWorkExperience, maxWorkExperience, startDate, endDate
        );
    }

    @GetMapping("/search/page")
    public Page<Resume> searchResumesWithPagination(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String education,
            @RequestParam(required = false) String major,
            @RequestParam(required = false) String expectedPosition,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Integer minWorkExperience,
            @RequestParam(required = false) Integer maxWorkExperience,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc") 
                ? Sort.by(sortBy).ascending() 
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return resumeService.searchResumesWithPagination(
                name, gender, education, major, expectedPosition, status,
                categoryId, minWorkExperience, maxWorkExperience, startDate, endDate, pageable
        );
    }

    @GetMapping("/status/{status}")
    public List<Resume> getResumesByStatus(@PathVariable String status) {
        return resumeService.findByStatus(status);
    }

    @GetMapping("/category/{categoryId}")
    public List<Resume> getResumesByCategory(@PathVariable Long categoryId) {
        return resumeService.findByCategoryId(categoryId);
    }
}
