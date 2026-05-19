package com.example.bai2_ss4.model;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Order {
    private String orderId;
    private String customerName;
    private String address;
    private String productId;
    private int quantity;
}
