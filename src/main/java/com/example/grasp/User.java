package com.example.grasp;

public class User {
    private String name;
    private Address address;

    public User(String name) {
        this.name = name;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }

    public void printUserInfo() {
        System.out.println("User: " + name);
        System.out.println("Address: " + address);
    }
}