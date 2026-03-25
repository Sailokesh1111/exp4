package com.klu.bean;

public class Student {

    private int id;
    private String name;
    private Address address;

    // Constructor Injection
    public Student(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // Setter Injection
    public Student() {}

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAddress(Address address) { this.address = address; }

    public void display() {
        System.out.println(id + " " + name + " " + address);
    }
}