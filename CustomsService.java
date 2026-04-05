package org.example;

public class CustomsService {
    public static int calculateCustoms(int p, int w) {
        int tarif ;
        tarif = p /100 + (w * 100);
        return tarif;
    }

}
