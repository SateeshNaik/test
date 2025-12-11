package org.example;// Java program to create three buttons
// with caption OK, SUBMIT, CANCEL
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class button {
    public static void main(String a[]) {
        new button();

    }
    button(){
        Frame f = new Frame("Employee Selection");
        f.setSize(400, 300);
        f.setLayout(null);
        f.setBackground(Color.black);

        Label lb = new Label("Select Employees:");
        lb.setBounds(50, 30, 200, 30);
        lb.setFont(new Font("Arial", Font.BOLD, 16));
        f.add(lb);


        Button b1 = new Button("Add");
        b1.setBounds(200, 70, 100, 30);
        f.add(b1);

        Button b2 = new Button("Delete");
        b2.setBounds(200, 110, 100, 30);
        f.add(b2);


        Button b3 = new Button("Update");
        b3.setBounds(200, 150, 100, 30);
        f.add(b3);


        f.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) {
            f.dispose();
        }
    });

        f.setSize(400, 400);
        f.setLayout(null);
        f.setVisible(true);
}
}