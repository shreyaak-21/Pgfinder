package com.yourname.pgfinder.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "pg_listings")
public class PGListing {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pgId;

    private Long ownerId;
    private String title;
    @Column(length = 2000) private String description;
    private String address;
    private String city;
    private Double latitude;
    private Double longitude;
    private BigDecimal rent;
    private BigDecimal deposit;
    private Integer rooms;
    @Enumerated(EnumType.STRING)
    private Role genderPref = Role.USER; // We'll override: better to use separate enum

    private String amenities; // comma separated
    private Timestamp createdAt = new Timestamp(System.currentTimeMillis());

    // getters & setters
    // ... generate or paste
}
