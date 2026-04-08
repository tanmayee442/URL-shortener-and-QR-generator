package com.example.urlshortener.controller;

import com.example.urlshortener.model.UrlMapping;
import com.example.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.net.URI;

import javax.imageio.ImageIO;

@RestController
@CrossOrigin(origins = "*")
public class UrlController {

    @Autowired
    private UrlService service;

    //creating a short url 
    @PostMapping("/shorten")
    public String shorten(
            @RequestParam String url,
            @RequestParam(required = false) String custom) {

        UrlMapping mapping = service.createShortUrl(url, custom);
        return "http://10.227.100.149:8081/" + mapping.getShortCode();
    }

    // Redirect to original URL
    @GetMapping("/{code:[a-zA-Z0-9]+}")
    public ResponseEntity<?> redirect(@PathVariable String code) {
        UrlMapping url = service.getOriginalUrl(code);

        if (url == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url.getOriginalUrl()))
                .build();
    }
    @GetMapping("/stats/{code}")
    public UrlMapping getStats(@PathVariable String code) {
        return service.getStats(code);
    }
    @GetMapping("/qr/{code}")
    public ResponseEntity<?> getQR(@PathVariable String code) throws Exception {
        UrlMapping url = service.getOriginalUrl(code);

        if (url == null) {
            return ResponseEntity.notFound().build();
        }

        String shortUrl = "http://localhost:8081/" + code;

        BufferedImage image = service.generateQRCode(shortUrl);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", baos);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(baos.toByteArray());
    }
}