package com.squiggy.rider_svc.controller;


import com.squiggy.api_spec.DTO.DeliveryPartnerStatus;
import com.squiggy.api_spec.DTO.OrderStatus;
import com.squiggy.rider_svc.service.DeliveryPartnerService;
import com.squiggy.rider_svc.service.event.EventsPubSub;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("v1/riders/")
public class DeliveryPartnerController {

    @Autowired
    DeliveryPartnerService deliveryPartnerService;
    @Autowired
    EventsPubSub eventsPubSub;

    @GetMapping("/reachedRestaurant")
    public ResponseEntity<Boolean> reached(){
        try{
            eventsPubSub.produce(DeliveryPartnerStatus.ARRIVED_AT_RESTAURANT);
            return new ResponseEntity<>(true, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/reachedDeliveryLocation")
    public ResponseEntity<Boolean> reachedDeliveryLocation(){
        try{
            eventsPubSub.produce(DeliveryPartnerStatus.ARRIVED_AT_LOCATION);
            return new ResponseEntity<>(true, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/delivered")
    public ResponseEntity<Boolean> delivered(){
        try{
            eventsPubSub.produce(OrderStatus.DELIVERED);
            return new ResponseEntity<>(true, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(false, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

