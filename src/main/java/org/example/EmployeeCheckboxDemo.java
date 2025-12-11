package org.example;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class EmployeeCheckboxDemo {

    public static void main(String[] args) {
        new EmployeeCheckboxDemo();
    }

    EmployeeCheckboxDemo() {
        Frame frame = new Frame("Employee Selection");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setBackground(Color.black);

        Label lbl = new Label("Select Employees:");
        lbl.setBounds(50, 30, 200, 30);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(lbl);


        Button addBtn = new Button("Add");
        addBtn.setBounds(200, 70, 100, 30);
        frame.add(addBtn);

        Button deleteBtn = new Button("Delete");
        deleteBtn.setBounds(200, 110, 100, 30);
        frame.add(deleteBtn);

        Button updateBtn = new Button("Update");
        updateBtn.setBounds(200, 150, 100, 30);
        frame.add(updateBtn);


        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setVisible(true);
    }
}
