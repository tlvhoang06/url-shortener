package com.project.urlshortener.service;

import com.project.urlshortener.dto.request.URLWriteRequest;

public interface UrlWriteService {
    String shorten(URLWriteRequest originalURL);
}
