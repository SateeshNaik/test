package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class App
{
        static SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        static Scanner sc=new Scanner(System.in);
        public static void main( String[] args )
        {
            while (true) {
                System.out.println("Welcome to Employe  Management System");
                System.out.println("Press 1-> addEmployee");
                System.out.println("Press 2-> getEmployee");
                System.out.println("Press 3-> deletEmployee");
                System.out.println("Press 4-> updateEmployee");
                System.out.println("Press other-> Exist");
                int ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        addEmployee();
                        break;
                    case 2:
                        getEmployee();
                        break;
                    case 3:
                        deleteEmployee();
                        break;
                    case 4:
                        updateEmployee();
                        break;
                    default:
                        System.out.println("Thanks for usinf employeMagement System");
                        factory.close();
                        return;
                }
            }

        }
        public static void addEmployee(){
            Session session=factory.openSession();
            Transaction transaction=session.beginTransaction();
            System.out.println("Enter Employee name,salary,email");
            Employee employee=new Employee(sc.next(),sc.nextInt(),sc.next());
            session.persist(employee);
            transaction.commit();
            session.close();

        }
        public static void getEmployee(){
            Session session=factory.openSession();
            Transaction transaction=session.beginTransaction();
            System.out.println("Enter Employee id");
            int id=sc.nextInt();
            Employee obj=session.find(Employee.class,id);
            if(obj!=null) {
                System.out.println(obj);
            } else {
                System.out.println(" Employee id withDoesnot exit");
            }
            transaction.commit();
            session.close();


        }
        public static void deleteEmployee(){
            Session session=factory.openSession();
            Transaction transaction=session.beginTransaction();
            System.out.println("Enter Employee id");
            int id=sc.nextInt();
            Employee obj=session.find(Employee.class,id);
            if(obj!=null) {
                session.remove(obj);
                System.out.println("Employee with id = "+ id +" Deleted");
            } else {
                System.out.println(" Employee id "+ id +"with Doesnot exit");
            }
            transaction.commit();
            session.close();

        }
        public static void updateEmployee(){
            Session session=factory.openSession();
            Transaction transaction=session.beginTransaction();
            System.out.println("Enter Employee id");
            int id=sc.nextInt();
            Employee obj=session.find(Employee.class,id);
            if(obj!=null) {
                System.out.println("Enter new name,salary and email");
                obj.setName(sc.next());
                obj.setSalary(sc.nextInt());
                obj.setEmail(sc.next());
                session.persist(obj);
                System.out.println("Employee updates successfully");
            } else {
                System.out.println(" Employee id "+ id +"with Doesnot exit");
            }
            transaction.commit();
            session.close();

        }

        }



