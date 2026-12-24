package com.example.Spring_Testing;

import org.springframework.stereotype.Service;

@Service
public class PriceCalculator {

    public double calculatePrice(double price,double discount){

        if (price < 0 ){
            throw new IllegalArgumentException("price cannot be zero");
        }

        if (discount < 0 || discount > 100){
            throw new IllegalArgumentException("discount should be grater than zero and less than 100");
        }
        return price - ((price*discount)/100);
    }
}
