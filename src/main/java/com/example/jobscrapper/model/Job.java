package com.example.jobscrapper.model;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "jobs", indexes = {
        @Index(name = "idx_title_company_location", columnList = "title, company, location")
})
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 512)
    private String title;

    @Column(length = 255)
    private String company;

    @Column(length = 255)
    private String location;

    @Column(length = 1024)
    private String url;

    @Column(length = 1024)
    private String applyLink;

    @Column(length = 255)
    private String salaryMin;

    @Column(length = 255)
    private String salaryMax;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String description;

    public Job() {}

    public Job(String title, String company, String location, String description, String salaryMin, String salaryMax, String url, String applyLink) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.description = description;
        this.salaryMin = salaryMin;
        this.salaryMax = salaryMax;
        this.url = url;
        this.applyLink = applyLink;
    }


    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getApplyLink() { return applyLink; }
    public void setApplyLink(String applyLink) { this.applyLink = applyLink; }

    public String getSalaryMin() { return salaryMin; }
    public void setSalaryMin(String salaryMin) { this.salaryMin = salaryMin; }

    public String getSalaryMax() { return salaryMax; }
    public void setSalaryMax(String salaryMax) { this.salaryMax = salaryMax; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Job)) return false;
        Job job = (Job) o;
        return Objects.equals(title, job.title) &&
                Objects.equals(company, job.company) &&
                Objects.equals(location, job.location) &&
                Objects.equals(description, job.description) &&
                Objects.equals(salaryMin, job.salaryMin) &&
                Objects.equals(salaryMax, job.salaryMax) &&
                Objects.equals(url, job.url) &&
                Objects.equals(applyLink, job.applyLink);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, company, location, description, salaryMin, salaryMax, url, applyLink);
    }
}
