package com.gulveryazilim.short_url.dto.response;

import java.io.Serial;
import java.io.Serializable;

public class ShortUrlResponseDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -8459043654764960456L;

    private String shortCode;

    public ShortUrlResponseDTO(String shortCode) {this.shortCode = shortCode;}

    public ShortUrlResponseDTO() {
    }
    public String getShortCode() {return shortCode;
    }
    public void setShortCode(String shortCode) {this.shortCode = shortCode;}
}
