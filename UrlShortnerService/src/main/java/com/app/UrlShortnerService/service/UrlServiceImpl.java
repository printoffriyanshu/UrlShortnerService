package com.app.UrlShortnerService.service;

import com.app.UrlShortnerService.dto.AnalyticalResponse;
import com.app.UrlShortnerService.dto.UrlRequest;
import com.app.UrlShortnerService.dto.UrlResponse;
import com.app.UrlShortnerService.entity.UrlMapping;
import com.app.UrlShortnerService.exception.InvalidUrlException;
import com.app.UrlShortnerService.exception.UrlNotFoundException;
import com.app.UrlShortnerService.repository.UrlRepository;
import com.app.UrlShortnerService.util.Base62Encoder;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.net.URI;

@Slf4j
@RequiredArgsConstructor
@Service
public class UrlServiceImpl implements UrlService{

    private  final UrlRepository urlRepository;
    private final Base62Encoder base62Encoder;

    @Override
    public UrlResponse createShortUrl(UrlRequest request) {
        if(!isValidUrl(request.getUrl())){
            log.warn("Invalid Url");
            throw new InvalidUrlException("Url Not Valid");
        }
        if(request.getUrl().length()>2000){
            log.warn("url is to long");
            throw new InvalidUrlException("Url too long");
        }
        UrlMapping entity=new UrlMapping();
        entity.setOriginalUrl(request.getUrl());
        UrlMapping urlMapping= urlRepository.save(entity);
        log.info("Entity Saved {}",entity);
        Long id=urlMapping.getId();
        String shortCode= base62Encoder.encodeBase62(id);
        urlMapping.setShortCode(shortCode);
        urlRepository.save(urlMapping);
        UrlResponse urlResponse =new UrlResponse();
        urlResponse.setShortCode(shortCode);
        urlResponse.setOriginalUrl(request.getUrl());
        log.info("Generated Short code for entity {} is {}",entity,shortCode);
        return urlResponse;
    }

    @Override
    @Transactional
    public String getOriginalUrl(String shortCode) {
      UrlMapping urlMapping=urlRepository.findByShortCode(shortCode)
              .orElseThrow(()->new UrlNotFoundException(
                      "Short code not found"));
      urlRepository.updateclickcount(urlMapping.getShortCode());
      return urlMapping.getOriginalUrl();
    }

    @Override
    public AnalyticalResponse getAnalyticDetail(String shortCode) {
        UrlMapping urlMappinp=urlRepository.findByShortCode(shortCode)
                .orElseThrow(()->new UrlNotFoundException("short code not found"));
        return new AnalyticalResponse(urlMappinp.getClickCount(),urlMappinp.getOriginalUrl(),urlMappinp.getShortCode());
    }

    private boolean isValidUrl(String url){
        try{
            URI uri =new URI(url);
            return uri.getScheme()!=null&&uri.getHost()!=null;
        }
        catch (Exception e){
            return false;
        }
    }
}
