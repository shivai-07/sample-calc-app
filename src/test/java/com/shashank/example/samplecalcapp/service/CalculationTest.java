package com.shashank.example.samplecalcapp.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculationTest
{
    private Calculation calc = null;
    @BeforeEach
    public void setUp()
    {
        calc = new Calculation();
    }

    @Test
    public void testAdd() {
        Assertions.assertNotNull(calc,"calculation object is null");
        Assertions.assertEquals(10, calc.add(5, 5));
    }

    @Test
    public void testSub() {
        Assertions.assertNotNull(calc,"calculation object is null");
        Assertions.assertEquals(0, calc.sub(5, 5));
    }

    @Test
    public void testMul() {
        Assertions.assertNotNull(calc,"calculation object is null");
        Assertions.assertEquals(10, calc.mul(5, 5));
    }

    @Test
    public void testDiv(){
        Assertions.assertNotNull(calc,"calculation object is null");
        Assertions.assertEquals(10, calc.div(5, 5));
}

}
