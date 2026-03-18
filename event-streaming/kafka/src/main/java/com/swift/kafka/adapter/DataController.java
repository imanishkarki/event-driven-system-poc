package com.swift.kafka.adapter;

import com.swift.kafka.payload.OrderRequest;
import com.swift.kafka.service.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DataController {

    private final OrderProducer orderProducer;

    @GetMapping("/get")
    public String getString(){
        return "Hello world";
    }

    @PostMapping("/single/order")
    public String placeOrder(@RequestBody OrderRequest request){
        orderProducer.sendOrder(request);
        return "single order done!!";

    }

    @PostMapping("/multiple/order")
    public String placeMultipleOrder(@RequestBody List<OrderRequest> requestList){
        orderProducer.sendOrders(requestList);
        return "Multiple order done!!";
    }


}
