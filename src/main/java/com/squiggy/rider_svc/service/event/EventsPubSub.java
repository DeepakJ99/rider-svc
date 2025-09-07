package com.squiggy.rider_svc.service.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.squiggy.api_spec.DTO.DeliveryPartnerStatus;
import com.squiggy.api_spec.DTO.OrderStatus;
import com.squiggy.api_spec.DTO.event.DeliveryPartnerEvent;
import com.squiggy.api_spec.DTO.event.OrderInitiationEvent;
import com.squiggy.api_spec.DTO.event.OrderStatusUpdateEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EventsPubSub {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private ObjectMapper mapper = new ObjectMapper();
    public EventsPubSub(KafkaTemplate<String, String> kafkatemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkatemplate;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "orders-channel", groupId = "rider-svc")
    public void consumeOrderEvent(String jsonString) throws JsonProcessingException {
        System.out.println("Consumed Json " + jsonString);
        try{
            OrderStatusUpdateEvent orderStatusUpdateEvent = mapper.readValue(jsonString, OrderStatusUpdateEvent.class);
            if(orderStatusUpdateEvent.getOrderStatus() == OrderStatus.READY_FOR_PICKUP)
                produce(DeliveryPartnerStatus.ASSIGNED);
        }
        catch(Exception e){
            produce(DeliveryPartnerStatus.READY);
        }
    }

    public void produce(DeliveryPartnerStatus status) throws JsonProcessingException {
        DeliveryPartnerEvent reply = new DeliveryPartnerEvent(UUID.randomUUID().toString(), status);
        kafkaTemplate.send("riders-channel", objectMapper.writeValueAsString(reply));
    }

    public void produce(OrderStatus status) throws JsonProcessingException {
        OrderStatusUpdateEvent reply = new OrderStatusUpdateEvent(UUID.randomUUID().toString(), status);
        kafkaTemplate.send("orders-channel", objectMapper.writeValueAsString(reply));
    }
}
