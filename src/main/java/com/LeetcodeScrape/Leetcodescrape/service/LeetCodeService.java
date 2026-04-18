package com.LeetcodeScrape.Leetcodescrape.service;

import com.LeetcodeScrape.Leetcodescrape.Entity.SubmissionEntity;
import com.LeetcodeScrape.Leetcodescrape.repo.SubmissionRepository;
import com.LeetcodeScrape.Leetcodescrape.util.ProgressUtil;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class LeetCodeService {

    private final SubmissionRepository repo;

    public LeetCodeService(SubmissionRepository repo) {
        this.repo = repo;
    }

    public void scrape(String username) {

        RestTemplate restTemplate = new RestTemplate();

        int offset = ProgressUtil.loadOffset(username);
        int batchSize = 10;

        while (true) {

            String url = "https://leetcode.com/api/submissions/?offset=" + offset + "&limit=" + batchSize;

            HttpHeaders headers = new HttpHeaders();
            headers.set("Cookie", "__stripe_mid=7c5d69ea-662c-46fd-a237-88ed8702723a27bc68; ip_check=(false, \"117.250.120.195\"); cf_clearance=d1brEyNbe3Yufsc_V_wt_QMpbV8goLrohTbjZaw1Kr4-1776492227-1.2.1.1-70VfZqn0Fuf6j1Ai_mOjhB_38YAvg40V8pJGq3Bfgw8uB3bW8OZfLXjMxU.wS4ou.4hVAlz4IuAa1HBGYEERo_ymxqXyEc64wyioX4oCX.OzPN4qpeDAP.IVYKcB9WEGPC9Y0pL5tMZBTvZkSJxcln94f1URpe05fPxNhIB_NBoJ6bltw5TFpGTWKmyLnreOdOBK7JQNGVrEQggWopFzpfJ252RRDVZR6viG2iB7KwzQxzGDcX28ivGadWXRjpnr0VITPYa9o7Uc7Azs2wXSY66zAgR775ugq6XZqSnxuyZDGFkZPr403OPCSI0frF1o9jI0j6Mo4QrnYpkb74NvPw; csrftoken=0luKQjUaqPvoybIJFQfOlFF9GLHqDQQT; messages=.eJyLjlaKj88qzs-Lz00tLk5MT1XSMdAxMtVRiswvVchILEtVKM5Mz0tNUcgvLdFT0lFSitXBpSO4NDkZKJJWmpNTCdOVmaeQWKwQlFiVmpoWH-wNMSEWAO65JmY:1wDymT:irunEitofllMGUblwxyE4kgKMkvv091wA0xWYIFXc3U; LEETCODE_SESSION=eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfYXV0aF91c2VyX2lkIjoiMTEyNDk4MTMiLCJfYXV0aF91c2VyX2JhY2tlbmQiOiJhbGxhdXRoLmFjY291bnQuYXV0aF9iYWNrZW5kcy5BdXRoZW50aWNhdGlvbkJhY2tlbmQiLCJfYXV0aF91c2VyX2hhc2giOiJkYjlhYzQ5M2VlOTk0MzUzNDMxOTZhZTZjOWIzYmFlMDZmMWZjM2ZmNmUwZWY0NDg3MWI0MjA1YjQ1MzNiNjlhIiwic2Vzc2lvbl91dWlkIjoiMmYyNTMzMmUiLCJpZCI6MTEyNDk4MTMsImVtYWlsIjoibWFoYW1tYWRyYXplZWZzaGFpa0BnbWFpbC5jb20iLCJ1c2VybmFtZSI6IlJBWkVFRl9TSEFJSyIsInVzZXJfc2x1ZyI6IlJBWkVFRl9TSEFJSyIsImF2YXRhciI6Imh0dHBzOi8vYXNzZXRzLmxlZXRjb2RlLmNvbS91c2Vycy9SQVpFRUZfU0hBSUsvYXZhdGFyXzE3NTcyNDIyOTAucG5nIiwicmVmcmVzaGVkX2F0IjoxNzc2NDkyMjI5LCJpcCI6IjExNy4yNTAuMTIwLjE5NSIsImlkZW50aXR5IjoiYjg3NTQzZWNiYzBiYTYxMGQ5ZjA2ZjlmMmM0MzJhNDYiLCJkZXZpY2Vfd2l0aF9pcCI6WyIxYTQ2ZjY1NWM0M2FkNjUzN2FmMGEyYmYwMDZlOTQxMyIsIjExNy4yNTAuMTIwLjE5NSJdLCJfc2Vzc2lvbl9leHBpcnkiOjEyMDk2MDB9.kERlZPkQeGDbR344nQ4uwl9ZMOr8l-M6kV2XtAQdpm0; INGRESSCOOKIE=7d386d043ae564cdcd4e67220e516220|8e0876c7c1464cc0ac96bc2edceabd27");
            headers.set("User-Agent", "Mozilla/5.0");
            headers.set("Referer", "https://leetcode.com/");

            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<Map> response;

            try {
                response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
            } catch (Exception e) {
                System.out.println("Blocked. Saving progress...");
                ProgressUtil.saveOffset(username, offset);
                break;
            }

            List<Map> submissions = (List<Map>) response.getBody().get("submissions_dump");

            if (submissions == null || submissions.isEmpty()) {
                ProgressUtil.saveOffset(username, 0);
                break;
            }

            for (Map sub : submissions) {

                if ("Accepted".equals(sub.get("status_display"))) {

                    String slug = (String) sub.get("title_slug");

                    if (!repo.existsByUsernameAndSlug(username, slug)) {

                        SubmissionEntity entityObj = new SubmissionEntity();
                        entityObj.setUsername(username);
                        entityObj.setTitle((String) sub.get("title"));
                        entityObj.setSlug(slug);
                        entityObj.setStatus("Accepted");

                        repo.save(entityObj);
                    }
                }
            }

            offset += batchSize;
            ProgressUtil.saveOffset(username, offset);

            try { Thread.sleep(1500); } catch (Exception e) {}
        }
    }
}