package com.tripnesta.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "travel_option")
@NoArgsConstructor
@Getter
@Setter
public class TravelOption {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Enumerated(EnumType.STRING)
    @Column(name = "travel_type", nullable = false)
    private TravelOptionEnum travelType;


    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private Category category;


    @Column(name = "travel_option_name", length = 30, nullable = false)
    private String name;


    @Column(name = "description", length = 200, nullable = false, unique = true)
    private String desc;


    @Column(name = "location", length = 20, nullable = false)
    private String location;


    @Column(name = "price", nullable = false)
    private Double price;


    @Column(name = "rating", nullable = false)
    private float rating;


    @Column(name = "provider_name", length = 20, nullable = false)
    private String providerName;


    @Column(name = "details", length = 30, nullable = false)
    private String details;


    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt;
    
    
    @Lob
    @Column(name = "image", columnDefinition = "LONGBLOB")
    private byte[] image;


    @Column(name = "image_type")
    private String imageType;

}