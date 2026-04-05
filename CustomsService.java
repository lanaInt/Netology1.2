package org.example;

public class CustomsService {
    public static final int DUTY_RATE = 100;
    public static int calculateCustoms(int price, int weight) {
        int dutyAmount ;
        dutyAmount = price /100 + (weight * DUTY_RATE);
        return dutyAmount;
    }
}
