package org.example;

import java.math.BigDecimal;

public class Box {
    private String sender;
    public String recipient;
    public double weight;
    double volume;
    BigDecimal cost;
    public String city;
    public int office;

    public Box(String sender, String recipient, double weight, double volume, BigDecimal cost, String city, int office) {
        this.sender = sender;
        this.recipient = recipient;
        this.weight = weight;
        this.volume = volume;
        this.cost = cost;
        this.city = city;
        this.office = office;
    }
}