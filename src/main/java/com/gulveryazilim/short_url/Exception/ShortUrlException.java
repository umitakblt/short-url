package com.gulveryazilim.short_url.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
public class ShortUrlException extends RuntimeException {
    private String key;

    public ShortUrlException(ShortUrlExceptionEnum shortUrlExceptionEnum) {
        super(shortUrlExceptionEnum.getMessage());
        this.key = shortUrlExceptionEnum.getKey();
    }
    public String getKey() {return key;}
}
