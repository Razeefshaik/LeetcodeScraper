package com.LeetcodeScrape.Leetcodescrape.service;


import com.LeetcodeScrape.Leetcodescrape.Entity.SubmissionEntity;
import com.LeetcodeScrape.Leetcodescrape.repo.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AnalyticsService {

    private final SubmissionRepository repo;

    public AnalyticsService(SubmissionRepository repo) {
        this.repo = repo;
    }

    public Map<String, Object> getStats(String username) {

        List<SubmissionEntity> list = repo.findByUsername(username);

        Map<String, Object> result = new HashMap<>();
        result.put("totalSolved", list.size());

        return result;
    }
}