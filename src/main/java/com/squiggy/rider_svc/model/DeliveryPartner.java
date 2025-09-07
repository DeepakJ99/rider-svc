package com.squiggy.rider_svc.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class DeliveryPartner {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @Column(unique = true, nullable = false)
    private String name;
    @Column(unique = true, nullable = false)
    private Double rating;
    @Column(unique = true, nullable = false)
    private Boolean isActive;

}
