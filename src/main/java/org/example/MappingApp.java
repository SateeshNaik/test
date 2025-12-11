package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class MappingApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name,email,phone of student");
        KodnestStudent kodnestStudent=new KodnestStudent(sc.next(),sc.next(),sc.next());
        System.out.println("Enter city,street,state,zipcode of student Address");
        Address address=new Address(sc.next(),sc.next(),sc.next(),sc.nextInt());
        kodnestStudent.setAddress(address);

        SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

       Session session= factory.openSession();
        Transaction transaction=session.beginTransaction();
        session.persist(kodnestStudent);
        transaction.commit();
        factory.close();
        session.close();
        sc.close();



    }
}
