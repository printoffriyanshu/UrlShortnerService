package com.app.UrlShortnerService.service;

import com.app.UrlShortnerService.dto.AnalyticalResponse;
import com.app.UrlShortnerService.dto.UrlRequest;
import com.app.UrlShortnerService.dto.UrlResponse;

public interface UrlService {
    UrlResponse createShortUrl(UrlRequest request);
    String getOriginalUrl(String shortCode);
    AnalyticalResponse getAnalyticDetail(String shortCode);
}
