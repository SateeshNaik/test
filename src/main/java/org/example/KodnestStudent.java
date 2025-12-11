package org.example;

import jakarta.persistence.*;
import org.hibernate.engine.internal.Cascade;

import javax.lang.model.element.NestingKind;
import java.util.Objects;

@Entity
@Table
public class KodnestStudent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    @Column
    String name;
    @Column
    String email;
    @Column
    String phone;
    @OneToOne(cascade=CascadeType.ALL)
    @JoinColumn(name ="address_id",referencedColumnName = "id")
    Address address;

    public KodnestStudent() {
    }

    public KodnestStudent(String name, String email, String phone, Address address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public KodnestStudent(int id, String name, String email, String phone, Address address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public KodnestStudent(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public KodnestStudent(String next, String next1, int i) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "KodnestStudent{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address=" + address +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KodnestStudent that = (KodnestStudent) o;
        return id == that.id && Objects.equals(name, that.name) && Objects.equals(email, that.email) && Objects.equals(phone, that.phone) && Objects.equals(address, that.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, phone, address);
    }
}
