package com.app.UrlShortnerService.dto;

import lombok.Data;

@Data
public class UrlResponse {
    String OriginalUrl;
    String ShortCode;
}
