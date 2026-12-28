package com.demo.myshop.model;

public record Order(int id,
                    int amount,
                    Coupon coupon) {

}