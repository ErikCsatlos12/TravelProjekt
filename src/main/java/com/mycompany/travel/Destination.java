package com.mycompany.travel;

public class Destination {
    private String name;
    private String city;
    private double price;
    private double rating;

    public Destination(String name, String city, double price, double rating) {
        this.name = name;
        this.city = city;
        this.price = price;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

   

    public String getCity() {
        return city;
    }

    public double getPrice() {
        return price;
    }

    public double getRating() {
        return rating;
    }

    @Override
    public String toString() {
        String priceText;
    if (price == 0) {
        priceText = "Free";
    } else {
        priceText = price + "Euro";
    }

        return name + " (" + city + ", ), Price: " + priceText + " , Rating: " + rating;
    }
}
