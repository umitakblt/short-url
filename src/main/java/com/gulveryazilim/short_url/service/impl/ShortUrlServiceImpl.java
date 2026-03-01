package com.gulveryazilim.short_url.service.impl;

import com.gulveryazilim.short_url.Exception.ShortUrlException;
import com.gulveryazilim.short_url.Exception.ShortUrlExceptionEnum;
import com.gulveryazilim.short_url.dto.request.ShortUrlRequestDTO;
import com.gulveryazilim.short_url.dto.response.ShortUrlResponseDTO;
import com.gulveryazilim.short_url.entity.ShortUrl;
import com.gulveryazilim.short_url.repository.ShortUrlRepository;
import com.gulveryazilim.short_url.service.ShortCodeGenerator;
import com.gulveryazilim.short_url.service.ShortUrlAsyncService;
import com.gulveryazilim.short_url.service.ShortUrlService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ShortUrlServiceImpl implements ShortUrlService{
    private static final Logger log = LoggerFactory.getLogger(ShortUrlServiceImpl.class);

    private final ShortUrlRepository shortUrlRepository;
    private final ShortUrlAsyncService shortUrlAsyncService;

    public ShortUrlServiceImpl(ShortUrlRepository shortUrlRepository, ShortUrlAsyncService shortUrlAsyncService) {
        this.shortUrlRepository = shortUrlRepository;
        this.shortUrlAsyncService = shortUrlAsyncService;
    }

    @Override
    public ShortUrlResponseDTO generateShortUrl(ShortUrlRequestDTO shortUrlRequestDTO) {
        String shortCode = ShortCodeGenerator.generateRandomCode();
        ShortUrl shortUrl = new ShortUrl();
        shortUrl.setShortCode(shortCode);
        shortUrl.setOriginalUrl(shortUrlRequestDTO.getOriginalUrl());
        this.shortUrlAsyncService.saveShortUrl(shortUrl);
        ShortUrlResponseDTO shortUrlResponseDTO = new ShortUrlResponseDTO();
        shortUrlResponseDTO.setShortCode(shortCode);
        return shortUrlResponseDTO;
    }

    @Cacheable(value="findOriginalUrl", key="#key")
    @Override
    public String findOriginalUrl(String key) {
        ShortUrl shortUrl = this.shortUrlRepository.findByShortCode(key).orElseThrow(() -> new ShortUrlException(ShortUrlExceptionEnum.SHORT_URL_DATABASE_OPERATION_EXCEPTION));
        shortUrl.setClickCount(shortUrl.getClickCount() + 1);
        this.shortUrlAsyncService.saveShortUrl(shortUrl);
        return shortUrl.getOriginalUrl();
    }


}
