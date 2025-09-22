package com.example.jobscrapper.service;

import com.example.jobscrapper.model.Job;
import com.example.jobscrapper.repository.JobRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Iterator;
import java.util.Optional;

@Service
public class JobScraperService {

    private static final String REMOTEOK_URL = "https://remoteok.com/remote-jobs.json";

    @Autowired
    private JobRepository jobRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Fetch RemoteOK JSON and save jobs to DB. Returns number of saved records.
     */
    public int scrapeRemoteOK() throws IOException, InterruptedException {
        Connection.Response response = Jsoup.connect(REMOTEOK_URL)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 " +
                        "(KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .ignoreContentType(true)
                .timeout(15000)
                .execute();

        String body = response.body();

        JsonNode root = objectMapper.readTree(body);
        if (!root.isArray()) return 0;

        int saved = 0;
        Iterator<JsonNode> it = root.elements();
        while (it.hasNext()) {
            JsonNode node = it.next();

            // Skip nodes without title
            String title = firstNonEmpty(
                    node.path("position").asText(null),
                    node.path("title").asText(null),
                    node.path("job_title").asText(null),
                    node.path("slug").asText(null)
            );
            if (title == null || title.isBlank()) continue;

            String company = firstNonEmpty(
                    node.path("company").path("name").asText(null),
                    node.path("company").asText(null),
                    node.path("company_name").asText(null)
            );
            if (company == null) company = "";

            String location = extractLocation(node);

            // Extract other fields
            String description = firstNonEmpty(
                    node.path("description").asText(null),
                    node.path("job_description").asText(null)
            );
            if (description == null) description = "";

            String salaryMin = node.path("salary_min").asText("");
            String salaryMax = node.path("salary_max").asText("");

            String url = node.path("url").asText("");
            String applyLink = node.path("apply_url").asText("");

            // Normalize strings
            title = title.trim();
            company = company.trim();
            location = location.trim();
            description = description.trim();
            salaryMin = salaryMin.trim();
            salaryMax = salaryMax.trim();
            url = url.trim();
            applyLink = applyLink.trim();

            // Avoid duplicates using repository
//            Optional<Job> existing = jobRepository.findByTitleAndCompanyAndLocation(title, company, location);
//            if (existing.isPresent()) continue;

            Job job = new Job(title, company, location, description, salaryMin, salaryMax, url, applyLink);
            jobRepository.save(job);
            saved++;

            Thread.sleep(50); // polite delay
        }
        return saved;
    }

    private String firstNonEmpty(String... vals) {
        for (String v : vals) {
            if (v != null && !v.isBlank()) return v;
        }
        return null;
    }

    private String extractLocation(JsonNode node) {
        JsonNode locNode = node.path("location");
        if (locNode.isArray() && locNode.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (JsonNode l : locNode) {
                if (!l.asText().isBlank()) {
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(l.asText());
                }
            }
            if (sb.length() > 0) return sb.toString();
        } else if (locNode.isTextual() && !locNode.asText().isBlank()) {
            return locNode.asText();
        }

        String country = node.path("country").asText(null);
        if (country != null && !country.isBlank()) return country;

        String region = node.path("region").asText(null);
        if (region != null && !region.isBlank()) return region;

        return "Remote";
    }
}
