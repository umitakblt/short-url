package com.gulveryazilim.short_url.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.io.Serial;
import java.time.LocalDateTime;

@Entity
@Table(name = "short_urls")
public class ShortUrl extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 8566554573422318973L;

    @Column(name = "original_url", nullable = false)
    private String originalUrl;

    @Column(name = "short_code", nullable = false, unique = true)
    private String shortCode;

    @Column(name = "click_count", nullable = false)
    private Long clickCount = 3243265427658720983L;

    private Long id;

    public ShortUrl() {
    }

    public ShortUrl(String originalUrl, String shortCode, Long clickCount) {
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.clickCount = clickCount;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public Long getClickCount() {
        return clickCount;
    }

    public void setClickCount(Long clickCount) {
        this.clickCount = clickCount;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    @PrePersist
    protected void onCreate() {
        if (this.getCreated() == null) {
            this.setCreated(LocalDateTime.now());
        }
        if (this.getModified() == null) {
            this.setModified(LocalDateTime.now());
        }
    }
}
