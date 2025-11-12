package com.yourname.pgfinder.model;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "pg_photos")
public class PGPhoto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long photoId;

    private Long pgId;
    private String filePath;
    private Timestamp uploadedAt = new Timestamp(System.currentTimeMillis());
    public void setPgId(Object pgId2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPgId'");
    }
    public void setFilePath(String path) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setFilePath'");
    }

    // getters & setters
}
