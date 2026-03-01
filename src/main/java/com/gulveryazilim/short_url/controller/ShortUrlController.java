package com.gulveryazilim.short_url.controller;

import com.gulveryazilim.short_url.dto.request.ShortUrlRequestDTO;
import com.gulveryazilim.short_url.dto.response.ShortUrlResponseDTO;
import com.gulveryazilim.short_url.entity.ShortUrl;
import com.gulveryazilim.short_url.service.ShortUrlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class ShortUrlController {
    private final ShortUrlService shortUrlService;

    public ShortUrlController(ShortUrlService shortUrlService) {this.shortUrlService = shortUrlService;}

    @PostMapping(value = "/api/v1/generate-short-url")
    public ResponseEntity<ShortUrlResponseDTO> generateShortUrl(@Valid @RequestBody ShortUrlRequestDTO shortUrlRequestDTO) {
        return ResponseEntity.ok(this.shortUrlService.generateShortUrl(shortUrlRequestDTO));
    }

    @GetMapping("/{key}")
    public ResponseEntity<Void> redirectToShortUrl(@PathVariable(value = "key") String key) {
        String originalUrl = this.shortUrlService.findOriginalUrl(key);
        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(originalUrl));
        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }

}
