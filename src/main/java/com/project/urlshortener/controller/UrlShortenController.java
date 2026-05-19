package com.project.urlshortener.controller;

import com.project.urlshortener.dto.request.URLWriteRequest;
import com.project.urlshortener.dto.response.URLWriteResponse;
import com.project.urlshortener.service.UrlWriteService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/url")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UrlShortenController {
    UrlWriteService urlWriteService;

    @NonFinal
    @Value("${app.base-url:http://localhost:8080}")
    String baseUrl;

    @PostMapping("/shorten")
    public ResponseEntity<URLWriteResponse> shortenUrl(@RequestBody @Valid URLWriteRequest request){

        String shortCode = urlWriteService.shorten(request);
        URLWriteResponse urlWriteResponse = new URLWriteResponse(baseUrl + "/" + shortCode);
        return ResponseEntity.status(HttpStatus.CREATED).body(urlWriteResponse);
    }
}
