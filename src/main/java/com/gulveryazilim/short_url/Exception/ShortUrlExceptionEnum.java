package com.gulveryazilim.short_url.Exception;

public enum ShortUrlExceptionEnum {
    SHORT_URL_DATABASE_OPERATION_EXCEPTION("DATABASE OPERATION EXCEPTION", "DATABASE_OPERATION_EXCEPTION");

    private final String message;
    private final String key;

    ShortUrlExceptionEnum(String key, String message) {
        this.message = message;
        this.key = key;
    }

    public String getMessage() {return message;}
    public String getKey() {return key;}
}
