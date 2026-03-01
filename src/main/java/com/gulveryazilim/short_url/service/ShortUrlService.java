package com.gulveryazilim.short_url.service;

import com.gulveryazilim.short_url.dto.request.ShortUrlRequestDTO;
import com.gulveryazilim.short_url.dto.response.ShortUrlResponseDTO;

public interface ShortUrlService {
    ShortUrlResponseDTO generateShortUrl (ShortUrlRequestDTO shortUrlRequestDTO);
    String findOriginalUrl (String key);
}
