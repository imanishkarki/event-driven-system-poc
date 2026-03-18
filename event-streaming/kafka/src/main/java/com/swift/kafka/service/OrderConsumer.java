package com.swift.kafka.service;

import com.swift.kafka.payload.OrderRequest;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

//    @KafkaListener(
//            topics = "order-topic",
//            groupId = "${spring.kafka.consumer.group-id}",
//            containerFactory = "kafkaListenerContainerFactory"
//    )
//    public  void consume(ConsumerRecord<String, OrderRequest> record){
//        System.out.println("RAW MESSAGE RECEIVED");
//        System.out.println("Key   : " + record.key());
//        System.out.println("Value : " + record.value());
//        System.out.println("Topic : " + record.topic());
//        System.out.println("Offset: " + record.offset());
//        //producer
//
  //   }
}
