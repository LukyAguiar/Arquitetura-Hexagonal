package com.aguiar.hexagonal.application.core.domain;

public class Addrees {

    public Addrees(String street, String city, String state) {
        this.street = street;
        this.city = city;
        this.state = state;
    }

    private String street;

    private String city;

    private String state;
}
