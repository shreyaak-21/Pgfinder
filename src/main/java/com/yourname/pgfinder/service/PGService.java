package com.yourname.pgfinder.service;

import com.yourname.pgfinder.model.PGListing;
import com.yourname.pgfinder.model.PGPhoto;
import com.yourname.pgfinder.repository.PGListingRepository;
import com.yourname.pgfinder.repository.PGPhotoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Map;

@Service
public class PGService {
    public final PGListingRepository listingRepo;
    private final PGPhotoRepository photoRepo;
    private final FileStorageService storage;

    public PGService(PGListingRepository listingRepo, PGPhotoRepository photoRepo, FileStorageService storage) {
        this.listingRepo = listingRepo;
        this.photoRepo = photoRepo;
        this.storage = storage;
    }

    public PGListing createListing(PGListing listing, MultipartFile[] photos) {
        PGListing saved = listingRepo.save(listing);
        if(photos != null) {
            for(MultipartFile f : photos) {
                if(!f.isEmpty()) {
                    String path = storage.storeFile(f);
                    PGPhoto p = new PGPhoto();
                    p.setPgId(saved.getPgId());
                    p.setFilePath(path);
                    photoRepo.save(p);
                }
            }
        }
        return saved;
    }
    public Optional<PGListing> getListingById(Long pgId) {
    return listingRepo.findById(pgId);
}


    public List<PGPhoto> getPhotos(Long pgId){
        return photoRepo.findByPgId(pgId);
    }

    // Return a list of maps with listing + distance
    public List<Map<String,Object>> searchNearby(double lat, double lon, double radiusKm){
        List<Object[]> rows = listingRepo.findWithinRadius(lat, lon, radiusKm);
        List<Map<String,Object>> out = new ArrayList<>();
        for(Object[] r : rows){
            // r contains all columns of pg_listings in same order + distance_km at end
            // simplest approach: extract using indices (careful). We'll use JPA mapping fallback in future.
            // Here we just return raw values for display
            out.add(Map.of("row", r));
        }
        return out;
    }
}
