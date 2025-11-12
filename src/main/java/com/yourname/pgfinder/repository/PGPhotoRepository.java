package com.yourname.pgfinder.repository;

import com.yourname.pgfinder.model.PGPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PGPhotoRepository extends JpaRepository<PGPhoto, Long> {
    List<PGPhoto> findByPgId(Long pgId);
}
