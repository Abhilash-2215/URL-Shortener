package com.urlshortner.UrlShortner.controller;

import com.urlshortner.UrlShortner.model.Url;
import com.urlshortner.UrlShortner.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("api/url/shorten")
    public ResponseEntity<Map<String, String>> shortenUrl(@RequestBody Map<String, Object> request) {
        String url = (String) request.get("url");
        Integer validity = request.containsKey("validity") ? (Integer) request.get("validity") : null;
        String customCode = (String) request.get("shortCode");

        Url savedUrl = urlService.createShortUrl(url, validity, customCode);

        Map<String, String> response = Map.of(
                "shortLink", "http://localhost:8080/" + savedUrl.getShortCode(),
                "expiry", savedUrl.getExpiresAt().toString()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{shortCode}")
    public RedirectView redirectToOriginalUrl(@PathVariable String shortCode) {
        Url url = urlService.getOriginalUrl(shortCode);
        return new RedirectView(url.getOriginalUrl());
    }

    @GetMapping("/retrieve/{shortCode}")
    public ResponseEntity<?> retrieveOriginalUrl(@PathVariable String shortCode) {
        Url url = urlService.getOriginalUrl(shortCode);
        return new ResponseEntity<>(url, HttpStatus.OK);
    }
}
