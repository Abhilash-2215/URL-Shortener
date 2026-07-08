package com.urlshortner.UrlShortner.repo;

import com.urlshortner.UrlShortner.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UrlRepo extends JpaRepository<Url,Long> {

    Optional<Url> findByShortCode(String shortCode);
}
