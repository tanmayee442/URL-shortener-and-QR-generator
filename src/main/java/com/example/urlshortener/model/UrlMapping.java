package com.example.urlshortener.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@Entity
@Table(name = "url_mapping")


public class UrlMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalUrl;

    @Column(unique = true)
    private String shortCode;

    private int clickCount;

    private LocalDateTime createdAt;

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public void setClickCount(int clickCount) {
        this.clickCount = clickCount;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
	

	public String getShortCode() {
		// TODO Auto-generated method stub
		return shortCode;
	}

	public String getOriginalUrl() {
		// TODO Auto-generated method stub
		return originalUrl;
	}

	public int getClickCount() {
		// TODO Auto-generated method stub
		return clickCount;
	}

    // getters and setters
}
