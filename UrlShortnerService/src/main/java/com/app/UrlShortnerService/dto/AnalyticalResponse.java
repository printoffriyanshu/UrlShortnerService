package com.app.UrlShortnerService.dto;

import lombok.Data;

@Data
public class AnalyticalResponse {
    private Long clickCount;
    private String orginalUrl;
    private String shortCode;

    public AnalyticalResponse(Long clickCount, String originalUrl, String shortCode) {
     this.clickCount=clickCount;
     this.orginalUrl=originalUrl;
     this.shortCode=shortCode;
    }
}
