package com.app.UrlShortnerService.controller;

import com.app.UrlShortnerService.dto.UrlRequest;
import com.app.UrlShortnerService.dto.UrlResponse;
import com.app.UrlShortnerService.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.net.URI;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlService urlService;
    public UrlController(UrlService urlService){
        this.urlService=urlService;
    }

    @PostMapping("/v1/create")
    public UrlResponse createShortUrl(@Valid @RequestBody UrlRequest request){
        return urlService.createShortUrl(request);
    }

    @GetMapping("/v1/{shortCode}")
    public ResponseEntity<Void> redirectOriginalUrl(@PathVariable String shortCode){
        String url=urlService.getOriginalUrl(shortCode);
        return  ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url))
                .build();
    }

}
