package com.app.UrlShortnerService.controller;

import com.app.UrlShortnerService.dto.AnalyticalResponse;
import com.app.UrlShortnerService.dto.UrlRequest;
import com.app.UrlShortnerService.dto.UrlResponse;
import com.app.UrlShortnerService.service.UrlService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.apache.coyote.Response;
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

    @Operation(summary = "Creates a Base62 encoded short URL for the given original URL.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "URL shortened successfully"),
            @ApiResponse(responseCode = "404", description = "URL not found"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @PostMapping("/v1/create")
    public ResponseEntity<UrlResponse> createShortUrl(@Valid @RequestBody UrlRequest request){
        UrlResponse response= urlService.createShortUrl(request);
        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Redirect short url")
    @ApiResponses({
            @ApiResponse(responseCode = "302", description = "URL Redirect successfully"),
            @ApiResponse(responseCode = "404", description = "URL not found"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping("/v1/{shortCode}")
    public ResponseEntity<Void> redirectOriginalUrl(@PathVariable String shortCode){
        String url=urlService.getOriginalUrl(shortCode);
        return  ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url))
                .build();
    }

    @Operation(summary = "Get analytics")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "URL Analytics generated"),
            @ApiResponse(responseCode = "404", description = "URL not found"),
            @ApiResponse(responseCode = "500", description = "Internal Server Error")
    })
    @GetMapping("/v1/analytics/{shortCode}")
    ResponseEntity<AnalyticalResponse> getAnalytics(@PathVariable String shortCode){
              AnalyticalResponse response= urlService.getAnalyticDetail(shortCode);
              return ResponseEntity.status(HttpStatus.OK)
                      .body(response);
    }

}
