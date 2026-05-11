package com.project.urlshortener.controller;

import com.project.urlshortener.service.UrlWriteService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/url")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UrlShortenController {
    UrlWriteService urlWriteService;

    @PostMapping("/shorten")
    public void shortenUrl(@RequestBody Map<String, String> request){

    }
}
