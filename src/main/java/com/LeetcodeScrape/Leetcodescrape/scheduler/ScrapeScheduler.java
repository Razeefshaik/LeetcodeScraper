package com.LeetcodeScrape.Leetcodescrape.scheduler;


import com.LeetcodeScrape.Leetcodescrape.service.LeetCodeService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScrapeScheduler {

    private final LeetCodeService service;

    public ScrapeScheduler(LeetCodeService service) {
        this.service = service;
    }

    @Scheduled(fixedDelay = 300000) // every 5 min
    public void run() {
        service.scrape("RAZEEF_SHAIK");
    }
}