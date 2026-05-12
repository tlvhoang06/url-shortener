package com.project.urlshortener.service.implement;

import com.project.urlshortener.service.UrlWriteService;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class URLWriteServiceImpl implements UrlWriteService {
    @NonFinal
    public String shorten(String originalURL){
        return "";
    }
}
