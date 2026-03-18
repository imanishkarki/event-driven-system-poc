package com.swift.kafka.service;

import com.swift.kafka.payload.OrderRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "order-topic";

    public void sendOrder(OrderRequest orderRequest){
        kafkaTemplate.send(TOPIC, orderRequest.getOrderId(), orderRequest);

    }

    public void sendOrders(List<OrderRequest> requestList){
        requestList.forEach(this::sendOrder);
    }

}
