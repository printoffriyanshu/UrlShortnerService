package com.app.UrlShortnerService.repository;

import com.app.UrlShortnerService.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlMapping,Long> {
    Optional<UrlMapping> findByShortCode(String shortCode);

    @Modifying
    @Query("""
   update  UrlMapping set clickCount=clickCount+1 where shortCode=:shortCode
      """)
    void updateclickcount(String shortCode);

}
