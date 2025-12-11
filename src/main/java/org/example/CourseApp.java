package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class CourseApp {
    public static void main(String[] args) {

        Course course1 = new Course("Java");
        Course course2 = new Course("SQL");
        Course course3 = new Course("DSA");

        Kodneststudents student = new Kodneststudents("omkar", "omar@1526", "35678383");

        course1.setKodnestStudents(student);
        course2.setKodnestStudents(student);
        course3.setKodnestStudents(student);

        List<Course> courses = new ArrayList<>();
        courses.add(course1);
        courses.add(course2);
        courses.add(course3);

        student.setCourses(courses);

        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(student);

        transaction.commit();
        session.close();
        factory.close();
    }
}
