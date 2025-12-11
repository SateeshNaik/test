package org.example;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String course_name;

    @ManyToOne
    @JoinColumn(name = "student_id", referencedColumnName = "id")
    private Kodneststudents kodnestStudents;

    public Course() {}

    public Course(String course_name) {
        this.course_name = course_name;
    }

    public Course(String course_name, Kodneststudents kodnestStudents) {
        this.course_name = course_name;
        this.kodnestStudents = kodnestStudents;
    }

    public int getId() {
        return id;
    }

    public String getCourse_name() {
        return course_name;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }

    public Kodneststudents getKodnestStudents() {
        return kodnestStudents;
    }

    public void setKodnestStudents(Kodneststudents kodnestStudents) {
        this.kodnestStudents = kodnestStudents;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", course_name='" + course_name + '\'' +
                '}';
    }
}
