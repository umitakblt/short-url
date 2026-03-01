package com.gulveryazilim.short_url.service.impl;

import com.gulveryazilim.short_url.Exception.ShortUrlException;
import com.gulveryazilim.short_url.Exception.ShortUrlExceptionEnum;
import com.gulveryazilim.short_url.entity.ShortUrl;
import com.gulveryazilim.short_url.repository.ShortUrlRepository;
import com.gulveryazilim.short_url.service.ShortUrlAsyncService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ShortUrlAsyncServiceImpl implements ShortUrlAsyncService {
    private static final Logger log = LoggerFactory.getLogger(ShortUrlAsyncServiceImpl.class);

    private final ShortUrlRepository shortUrlRepository;

    public ShortUrlAsyncServiceImpl(ShortUrlRepository shortUrlRepository) {this.shortUrlRepository = shortUrlRepository;}

    @Async
    @Override
    public void saveShortUrl(ShortUrl shortUrl) {

        try {
            this.shortUrlRepository.save(shortUrl);
        } catch (Exception exception) {
            log.error("ShortUrlServiceImpl.generateShortUrl(): exceptionMessage : {}", exception.getMessage(), exception);
            throw new ShortUrlException(ShortUrlExceptionEnum.SHORT_URL_DATABASE_OPERATION_EXCEPTION);
        }
    }
}
