package com.example.phamtri_23001971;

public class Product {
    private int id;
    private String name;
    private double price;
    private String unit;

    // Constructor khi chưa có ID
    public Product(String name, double price, String unit) {
        this.name = name;
        this.price = price;
        this.unit = unit;
    }

    // Constructor khi có ID
    public Product(int id, String name, double price, String unit) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.unit = unit;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getUnit() { return unit; }

    @Override
    public String toString() {
        return name + " - " + price + " - " + unit;
    }
}
