package com.example.Spring_Testing.service;


import com.example.Spring_Testing.PriceCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PriceCalculatorTest {

    private PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    void PriceCalculatorTest1(){

        //arrange --> intial input
        double price = 1000;
        double discount = 20;
        //act --> action performed
        double actualprice = priceCalculator.calculatePrice(price,discount);
        //assertion --> expected output
        assertEquals(800,actualprice);
    }

    @Test
    void rejectDiscountAbove100()  {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                ()-> priceCalculator.calculatePrice(1000,120));

        assertEquals("discount should be grater than zero and less than 100",exception.getMessage());
    }
}
