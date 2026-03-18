package com.swift.serviceb.payload;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    private String orderId;

    private Long price;

    private String productName;

    private LocalDateTime createdAt= LocalDateTime.now();
}
