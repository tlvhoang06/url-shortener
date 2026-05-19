package com.project.urlshortener.repository;

import com.project.urlshortener.entity.URL;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepository extends JpaRepository<URL, Long> {
    // find original url based on short code
    Optional<URL> findByShortCode(String shortCode);

    // find short url based on original url
    Optional<URL> findByOriginalUrl(String originalUrl);
}
