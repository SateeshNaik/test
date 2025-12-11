package org.example;

import javax.swing.*;
import java.awt.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class EmployeeManagementGUI extends JFrame {

    SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

    JTextField txtId, txtName, txtSalary, txtEmail;
    JTextArea output;

    public EmployeeManagementGUI() {

        setTitle("Employee Management System (Hibernate + Swing)");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(230, 240, 255));

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Color fieldColor = new Color(255, 255, 240);

        JLabel lblId = new JLabel("Employee ID:");
        lblId.setFont(labelFont);

        JLabel lblName = new JLabel("Name:");
        lblName.setFont(labelFont);

        JLabel lblSalary = new JLabel("Salary:");
        lblSalary.setFont(labelFont);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(labelFont);

        txtId = new JTextField(20);
        txtId.setBackground(fieldColor);

        txtName = new JTextField(20);
        txtName.setBackground(fieldColor);

        txtSalary = new JTextField(20);
        txtSalary.setBackground(fieldColor);

        txtEmail = new JTextField(20);
        txtEmail.setBackground(fieldColor);

        JButton btnAdd = new JButton("Add Employee");
        styleButton(btnAdd, new Color(46, 109, 204));

        JButton btnGet = new JButton("Get Employee");
        styleButton(btnGet, new Color(69, 219, 52));

        JButton btnDelete = new JButton("Delete Employee");
        styleButton(btnDelete, new Color(231, 76, 60));

        JButton btnUpdate = new JButton("Update Employee");
        styleButton(btnUpdate, new Color(15, 215, 241));

        // ----- Layout Placement (Column-wise) -----

        gbc.gridx = 0; gbc.gridy = 0;
        add(lblId, gbc);
        gbc.gridx = 1;
        add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(lblName, gbc);
        gbc.gridx = 1;
        add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(lblSalary, gbc);
        gbc.gridx = 1;
        add(txtSalary, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        add(lblEmail, gbc);
        gbc.gridx = 1;
        add(txtEmail, gbc);

        // Add Employee button
        gbc.gridx = 1; gbc.gridy = 4;
        add(btnAdd, gbc);

        // Panel of other buttons in one row
        JPanel btnPanel = new JPanel();
        btnPanel.add(btnGet);
        btnPanel.add(btnDelete);
        btnPanel.add(btnUpdate);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        add(btnPanel, gbc);

        // Output Area
        output = new JTextArea(12, 45);
        output.setEditable(false);
        output.setBackground(new Color(245, 245, 245));
        output.setBorder(BorderFactory.createLineBorder(Color.red));

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        add(new JScrollPane(output), gbc);

        // ---------- Event Listeners ----------
        btnAdd.addActionListener(e -> addEmployee());
        btnGet.addActionListener(e -> getEmployee());
        btnDelete.addActionListener(e -> deleteEmployee());
        btnUpdate.addActionListener(e -> updateEmployee());

    }

    private void styleButton(JButton btn, Color bgColor) {
        btn.setFocusPainted(false);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(160, 35));
    }

    private void addEmployee() {
        output.setText("");
        try {
            Session session = factory.openSession();
            Transaction tx = session.beginTransaction();

            Employee emp = new Employee(
                    txtName.getText(),
                    Integer.parseInt(txtSalary.getText()),
                    txtEmail.getText()
            );

            session.persist(emp);
            tx.commit();
            session.close();

            output.append("Employee Added:\n" + emp + "\n\n");
        } catch (Exception ex) {
            output.append("ERROR Adding Employee: " + ex.getMessage() + "\n\n");
        }
    }

    private void getEmployee() {
        output.setText("");
        try {
            Session session = factory.openSession();
            int id = Integer.parseInt(txtId.getText());

            Employee emp = session.find(Employee.class, id);

            if (emp != null)
                output.append("Employee Found:\n" + emp + "\n\n");
            else
                output.append("Employee NOT FOUND for ID " + id + "\n\n");

            session.close();
        } catch (Exception ex) {
            output.append("ERROR Fetching Employee: " + ex.getMessage() + "\n\n");
        }
    }

    private void deleteEmployee() {
        output.setText("");
        try {
            Session session = factory.openSession();
            Transaction tx = session.beginTransaction();

            int id = Integer.parseInt(txtId.getText());
            Employee emp = session.find(Employee.class, id);

            if (emp != null) {
                session.remove(emp);
                tx.commit();
                output.append("Employee Deleted: " + id + "\n\n");
            } else {
                output.append("No Employee found for ID: " + id + "\n\n");
            }

            session.close();
        } catch (Exception ex) {
            output.append("ERROR Deleting Employee: " + ex.getMessage() + "\n\n");
        }
    }

    private void updateEmployee() {
        output.setText("");
        try {
            Session session = factory.openSession();
            Transaction tx = session.beginTransaction();

            int id = Integer.parseInt(txtId.getText());
            Employee emp = session.find(Employee.class, id);

            if (emp != null) {
                emp.setName(txtName.getText());
                emp.setSalary(Integer.parseInt(txtSalary.getText()));
                emp.setEmail(txtEmail.getText());

                session.persist(emp);
                tx.commit();

                output.append("Employee Updated:\n" + emp + "\n\n");
            } else {
                output.append("Employee NOT FOUND for ID " + id + "\n\n");
            }

            session.close();
        } catch (Exception ex) {
            output.append("ERROR Updating Employee: " + ex.getMessage() + "\n\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EmployeeManagementGUI().setVisible(true);
        });
    }
}
