package com.LeetcodeScrape.Leetcodescrape.controller;

import com.LeetcodeScrape.Leetcodescrape.Entity.SubmissionEntity;
import com.LeetcodeScrape.Leetcodescrape.model.Submission;
import com.LeetcodeScrape.Leetcodescrape.repo.SubmissionRepository;
import com.LeetcodeScrape.Leetcodescrape.service.AnalyticsService;
import com.LeetcodeScrape.Leetcodescrape.service.LeetCodeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.FileWriter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/leetcode")
public class LeetCodeController {

    private final LeetCodeService service;
    private final AnalyticsService analytics;

    private final SubmissionRepository repo;
    public LeetCodeController(LeetCodeService service, AnalyticsService analytics, SubmissionRepository repo) {
        this.service = service;
        this.analytics = analytics;
        this.repo = repo;
    }

    @GetMapping("/scrape/{username}")
    public String scrape(@PathVariable String username) {
        service.scrape(username);
        return "Scraping started...";
    }

    @GetMapping("/stats/{username}")
    public Map<String, Object> stats(@PathVariable String username) {
        return analytics.getStats(username);
    }

    @GetMapping("/summary/{username}")
    public Map<String, Object> summary(@PathVariable String username) {

        List<SubmissionEntity> list = repo.findByUsername(username);

        Map<String, Object> res = new HashMap<>();
        res.put("totalSolved", list.size());

        return res;
    }

    @GetMapping("/all/{username}")
    public List<SubmissionEntity> getAll(@PathVariable String username) {
        return repo.findByUsername(username);
    }

    @GetMapping("/download/{username}")
    public ResponseEntity<byte[]> download(@PathVariable String username) {

        List<SubmissionEntity> list = repo.findByUsername(username);

        StringBuilder sb = new StringBuilder();
        sb.append("Title,Slug,Status\n");

        for (SubmissionEntity s : list) {
            sb.append(s.getTitle()).append(",")
                    .append(s.getSlug()).append(",")
                    .append(s.getStatus()).append("\n");
        }

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=problems.csv")
                .body(sb.toString().getBytes());
    }


    @GetMapping("/export/{username}")
    public String export(@PathVariable String username) {

        List<SubmissionEntity> list = repo.findByUsername(username);

        try {
            FileWriter writer = new FileWriter(username + "_problems.csv");

            writer.append("Title,Slug,Status\n");

            for (SubmissionEntity s : list) {
                writer.append(s.getTitle())
                        .append(",")
                        .append(s.getSlug())
                        .append(",")
                        .append(s.getStatus())
                        .append("\n");
            }

            writer.flush();
            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "CSV exported successfully!";
    }
}