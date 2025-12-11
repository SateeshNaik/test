package org.example;

import jakarta.persistence.*;

@Entity
@Table
public class Address {
    @Id
            @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column
    String city;
    @Column
    String street;
    @Column
    String state;
    @Column
    int zipcode;

    public Address() {
    }

    public Address(String city, String street, String state,int zipcode) {
        this.street = street;
        this.city = city;
        this.state = state;
        this.zipcode=zipcode;
    }

    public Address(int iid, String city, String street, String state,int zipcode) {
        this.id = iid;
        this.city = city;
        this.street = street;
        this.state = state;
        this.zipcode=zipcode;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Address{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", street='" + street + '\'' +
                ", state='" + state + '\'' +
                ", zipcode=" + zipcode +
                '}';
    }
}
