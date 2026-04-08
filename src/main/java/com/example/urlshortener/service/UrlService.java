package com.example.urlshortener.service;

import com.example.urlshortener.model.UrlMapping;
import com.google.zxing.*;
import com.google.zxing.client.j2se.*;
import com.google.zxing.common.*;

import java.awt.image.BufferedImage;

import com.example.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    public String generateShortCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }

        return code.toString();
    }

    public UrlMapping createShortUrl(String originalUrl, String customCode) {
    	System.out.println("CUSTOM RECEIVED IN SERVICE: " + customCode);
        String code;

        
        if (customCode != null && !customCode.isEmpty()) {

           
            if (repository.existsByShortCode(customCode)) {
                throw new RuntimeException("Custom code already taken");
            }

            code = customCode;

        } else {
            
            do {
                code = generateShortCode();
            } while (repository.existsByShortCode(code));
        }

        UrlMapping url = new UrlMapping();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(code);
        url.setClickCount(0);
        url.setCreatedAt(LocalDateTime.now());

        return repository.save(url);
    }

    public UrlMapping getOriginalUrl(String code) {
        UrlMapping url = repository.findByShortCode(code).orElse(null);

        if (url != null) {
            url.setClickCount(url.getClickCount() + 1); 
            repository.save(url); 
        }

        return url;
    }
    public UrlMapping getStats(String code) {
        return repository.findByShortCode(code).orElse(null);
    }
    public BufferedImage generateQRCode(String text) throws Exception {
        BitMatrix matrix = new MultiFormatWriter().encode(
                text,
                BarcodeFormat.QR_CODE,
                200,
                200
        );

        return MatrixToImageWriter.toBufferedImage(matrix);
    }
}