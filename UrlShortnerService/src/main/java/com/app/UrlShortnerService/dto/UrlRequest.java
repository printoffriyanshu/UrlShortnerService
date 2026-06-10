package com.app.UrlShortnerService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UrlRequest {
    @NotBlank(message = "url must not be blank")
    String url;
}
