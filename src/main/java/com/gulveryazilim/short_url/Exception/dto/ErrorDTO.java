package com.gulveryazilim.short_url.Exception.dto;

import org.springframework.http.HttpStatus;

import java.io.Serializable;

public class ErrorDTO implements Serializable {
    private String message;
    private HttpStatus status;
    private int code;
    private String key;

    public ErrorDTO() {
    }

    public ErrorDTO(String message, HttpStatus status, int code, String key) {
        this.message = message;
        this.status = status;
        this.code = code;
        this.key = key;
    }

    public String getMessage() {return message;}
    public HttpStatus getStatus() {return status;}
    public int getCode() {return code;}
    public String getKey() {return key;}
    public void setMessage(String message) {this.message = message;}
    public void setStatus(HttpStatus status) {this.status = status;}
    public void setCode(int code) {this.code = code;}
    public void setKey(String key) {this.key = key;}
}
