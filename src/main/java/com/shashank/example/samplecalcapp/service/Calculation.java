package com.shashank.example.samplecalcapp.service;

public class Calculation
{
    public  double add(double a, double b)
    {
        return a+b;
    }
    public  double sub(double a, double b)
    {
        return a-b;
    }
    public  double mul(double a, double b)
    {
        return a*b;
    }
    public double div(double a, double b)
    {
        return b>0?a/b:0;
    }
}

