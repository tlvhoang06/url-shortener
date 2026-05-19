package com.project.urlshortener.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.validator.constraints.URL;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class URLWriteRequest {
    @URL(message = "Invalid URL format")
    @NotBlank(message = "URL cannot be blank")
    String url;

    Integer expireDays;
}
