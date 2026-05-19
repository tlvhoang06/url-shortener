package com.project.urlshortener.service.implement;

import com.project.urlshortener.dto.request.URLWriteRequest;
import com.project.urlshortener.entity.URL;
import com.project.urlshortener.repository.UrlRepository;
import com.project.urlshortener.service.UrlWriteService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class URLWriteServiceImpl implements UrlWriteService {
    UrlRepository urlRepository;

    @Override
    public String shorten(URLWriteRequest request) {
        LocalDateTime now = LocalDateTime.now();

        Optional<URL> existing = urlRepository.findByOriginalUrl(request.getUrl());
        if (existing.isPresent()) {
            URL url = existing.get();
            if (url.getExpiration() == null || url.getExpiration().isAfter(now)) {
                return url.getShortCode();
            }

            // rotate code and update expiration
            url.setShortCode(generateUniqueShortCode());
            url.setExpiration(expirationOf(request, now));
            urlRepository.save(url);
            return url.getShortCode();
        }

        URL newUrl = URL.builder()
                .shortCode(generateUniqueShortCode())
                .originalUrl(request.getUrl())
                .expiration(expirationOf(request, now))
                .build();
        return urlRepository.save(newUrl).getShortCode();
    }

    private LocalDateTime expirationOf(URLWriteRequest request, LocalDateTime now) {
        Integer expireDays = request.getExpireDays();
        if (expireDays == null) return null;
        if (expireDays <= 0) return now;
        return now.plusDays(expireDays);
    }

    private String generateUniqueShortCode() {
        for (int i = 0; i < 10; i++) {
            String code = randomBase62(7);
            if (urlRepository.findByShortCode(code).isEmpty()) return code;
        }
        throw new IllegalStateException("Failed to generate unique short code after retries");
    }

    private static final char[] BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

    private static String randomBase62(int len) {
        ThreadLocalRandom r = ThreadLocalRandom.current();
        char[] out = new char[len];
        for (int i = 0; i < len; i++) out[i] = BASE62[r.nextInt(BASE62.length)];
        return new String(out);
    }
}

