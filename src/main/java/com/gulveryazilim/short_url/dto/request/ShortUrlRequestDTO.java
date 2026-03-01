package com.gulveryazilim.short_url.dto.request;

import com.gulveryazilim.short_url.annotation.ContainsUrl;
import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

public class ShortUrlRequestDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -1235384957435348439L;

    public ShortUrlRequestDTO(String originalUrl) {this.originalUrl = originalUrl; }

    @NotBlank(message = "Value of url con not be empty!")
    @ContainsUrl(message = "It should has url")
    public String originalUrl;

    public String getOriginalUrl() {return originalUrl;}

    public void setOriginalUrl(String originalUrl) {this.originalUrl = originalUrl;}

}
