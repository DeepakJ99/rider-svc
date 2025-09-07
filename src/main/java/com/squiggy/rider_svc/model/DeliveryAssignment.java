package com.squiggy.rider_svc.model;

import com.squiggy.api_spec.DTO.DeliveryPartnerStatus;
import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Data
public class DeliveryAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(unique = true, nullable = false)
    private UUID deliveryPartnerId;

    @Column(unique = true, nullable = false)
    private UUID orderId;

    @Column(nullable = false)
    private DeliveryPartnerStatus status;

}
