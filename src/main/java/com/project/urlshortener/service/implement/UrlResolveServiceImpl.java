package com.project.urlshortener.service.implement;

import com.project.urlshortener.entity.URL;
import com.project.urlshortener.exception.UrlNotFoundException;
import com.project.urlshortener.repository.UrlRepository;
import com.project.urlshortener.service.UrlResolveService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UrlResolveServiceImpl implements UrlResolveService {
    UrlRepository urlRepository;

    @Override
    public String resolveOriginalUrl(String shortCode) {
        URL url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new UrlNotFoundException("Short code not found: " + shortCode));

        LocalDateTime exp = url.getExpiration();
        if (exp != null && !exp.isAfter(LocalDateTime.now())) {
            throw new UrlNotFoundException("Short code expired: " + shortCode);
        }
        return url.getOriginalUrl();
    }
}

