package com.hrms.resume.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/resumes")
    public String resumes() {
        return "resumes";
    }

    @GetMapping("/resumes/add")
    public String addResume() {
        return "resume-form";
    }

    @GetMapping("/resumes/edit/{id}")
    public String editResume() {
        return "resume-form";
    }

    @GetMapping("/categories")
    public String categories() {
        return "categories";
    }

    @GetMapping("/statistics")
    public String statistics() {
        return "statistics";
    }

    @GetMapping("/search")
    public String search() {
        return "search";
    }
}
