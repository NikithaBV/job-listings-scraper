package com.example.jobscrapper.controller;

import com.example.jobscrapper.repository.JobRepository;
import com.example.jobscrapper.service.JobScraperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private JobScraperService scraperService;

    @GetMapping
    public java.util.List<?> getAllJobs() {
        return jobRepository.findAll();
    }

    @PostMapping("/scrape-remoteok")
    public String scrapeRemoteOk() {
        try {
            int saved = scraperService.scrapeRemoteOK();
            return "RemoteOK scraping complete — saved " + saved + " new jobs.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error scraping: " + e.getMessage();
        }
    }
}
