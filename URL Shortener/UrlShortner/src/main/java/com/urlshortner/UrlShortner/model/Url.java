package com.urlshortner.UrlShortner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Entity
@Table(name="url")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Component
public class Url{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;
    @Column(name="originalurl")
    private String originalUrl;
    @Column(name="shortcode")
    private String shortCode;
    @Column(name="createdat")
    private LocalDateTime createdAt=LocalDateTime.now();
    @Column(name="expiresat")
    private LocalDateTime expiresAt;
}
