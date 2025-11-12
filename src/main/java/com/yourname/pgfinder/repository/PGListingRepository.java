package com.yourname.pgfinder.repository;

import com.yourname.pgfinder.model.PGListing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PGListingRepository extends JpaRepository<PGListing, Long> {

    // Haversine native query to get distance (returns pg columns + distance)
    @Query(value = "SELECT pg.*, " +
            "(6371 * acos( cos(radians(:lat)) * cos(radians(latitude)) * cos(radians(longitude) - radians(:lon)) + sin(radians(:lat)) * sin(radians(latitude)) ) ) AS distance_km " +
            "FROM pg_listings AS pg " +
            "HAVING distance_km <= :radius " +
            "ORDER BY distance_km ASC", nativeQuery = true)
    List<Object[]> findWithinRadius(@Param("lat") double lat, @Param("lon") double lon, @Param("radius") double radius);
}
