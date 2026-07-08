package com.urlshortner.UrlShortner.service;

import com.urlshortner.UrlShortner.model.Url;
import com.urlshortner.UrlShortner.repo.UrlRepo;
import org.hibernate.internal.util.StringHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class UrlService {
    @Autowired
    UrlRepo urlRepo;
    @Autowired
    Url url;

   public Url createShortUrl(String originalUrl, Integer validity,String  customCode){
       String shortCode=(customCode !=null)? customCode:generateCode();

       if(urlRepo.findByShortCode(shortCode).isPresent()){
           throw new RuntimeException("Short Code Alredy exists");
       }

       url.setOriginalUrl(originalUrl);
       url.setShortCode(shortCode);
       url.setExpiresAt(LocalDateTime.now().plusMinutes(validity!=null?validity:30));
       return urlRepo.save(url);
   }

   public Url getOriginalUrl(String code){
       return  urlRepo.findByShortCode(code).orElseThrow();
   }
   private String generateCode(){
       return UUID.randomUUID().toString().substring(0,6);
   }
}
