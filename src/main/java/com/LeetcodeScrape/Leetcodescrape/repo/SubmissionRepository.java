package com.LeetcodeScrape.Leetcodescrape.repo;

import com.LeetcodeScrape.Leetcodescrape.Entity.SubmissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<SubmissionEntity, Long> {

    boolean existsByUsernameAndSlug(String username, String slug);

    List<SubmissionEntity> findByUsername(String username);
}