package GUI;

import Entity.*;
import File.FileIO;
import Interfaces.*;
import Manager.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class EmployeeManagerPage extends JFrame implements ActionListener 
{
    private JTextField deptNoField, deptNameField;
    private JTextField empIdField, empNameField, empPositionField, empSalaryField, empDeptNoField;
    private JTextArea screen;
    private JButton addDeptBtn, removeDeptBtn;
    private JButton addEmpBtn, removeEmpBtn, updateEmpBtn, saveBtn;
    private DepartmentManagerInterface deptManager;
    private EmployeeManagerInterface empManager;

    Font font15 = new Font("Poppins", Font.PLAIN, 15);

    public EmployeeManagerPage() 
    {
        super("Employee Management System");
        setSize(950, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        setIconImage(new ImageIcon("Images/icon.png").getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Initialize managers
        deptManager = new DepartmentManager();
        empManager = new EmployeeManager(((DepartmentManager) deptManager).getDepartments());

        // Background
        getContentPane().setBackground(Color.decode("#D0E8F2"));

        FileIO.loadFromFile(((DepartmentManager) deptManager).getDepartments());

        // Department Section
        createLabel(20, 10, 220, 30, "Department Section");
        deptNoField = createTextField(130, 50, 220, 30, "Dept No:");
        deptNameField = createTextField(130, 90, 220, 30, "Dept Name:");

        addDeptBtn = createButton(20, 140, 130, 35, "Add Dept");
        removeDeptBtn = createButton(210, 140, 130, 35, "Remove Dept");

        // Employee Section
        createLabel(20, 200, 220, 30, "Employee Section");
        empIdField = createTextField(130, 240, 220, 30, "ID:");
        empNameField = createTextField(130, 280, 220, 30, "Name:");
        empPositionField = createTextField(130, 320, 220, 30, "Position:");
        empSalaryField = createTextField(130, 360, 220, 30, "Salary:");
        empDeptNoField = createTextField(130, 400, 220, 30, "Dept No:");

        addEmpBtn = createButton(20, 450, 130, 35, "Add Emp");
        removeEmpBtn = createButton(210, 450, 130, 35, "Remove Emp");
        updateEmpBtn = createButton(20, 495, 130, 35, "Update Emp");

        saveBtn = createButton(20, 560, 130, 35, "Save Data");

        // Screen
        screen = new JTextArea();
        screen.setEditable(false);
        screen.setFont(new Font("Poppins", Font.PLAIN, 16));
        screen.setBackground(Color.WHITE);
        screen.setForeground(Color.BLACK);

        JScrollPane scrollPane = new JScrollPane(screen);
        scrollPane.setBounds(500, 50, 400, 550);
        add(scrollPane);

        updateScreen();
        setVisible(true);
    }

    private JLabel createLabel(int x, int y, int width, int height, String text) 
    {
        JLabel label = new JLabel(text);
        label.setFont(font15);
        label.setBounds(x, y, width, height);
        add(label);
        return label;
    }

    private JTextField createTextField(int x, int y, int width, int height, String label) 
    {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(x - 100, y, 100, 30);
        lbl.setFont(font15);
        add(lbl);

        JTextField textField = new JTextField();
        textField.setBounds(x, y, width, height);
        textField.setFont(font15);
        add(textField);

        return textField;
    }

    private JButton createButton(int x, int y, int width, int height, String text) 
    {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFont(font15);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.addActionListener(this);
        add(button);
        return button;
    }

    public void updateScreen() 
    {
        String allDeptData = "";

        for (Department d : deptManager.getDepartments()) 
        {
            if (d != null) 
            {
                allDeptData += "------- " + d.getName() + " (Dept " + d.getDeptNo() + ") -------\n";
                for (Employee e : d.getEmployees()) 
                {
                    if (e != null) 
                    {
                        allDeptData += "ID: " + e.getId() + "\n";
                        allDeptData += "Name: " + e.getName() + "\n";
                        allDeptData += "Position: " + e.getPosition() + "\n";
                        allDeptData += "Salary: " + e.getSalary() + "\n";
                        allDeptData += "Dept No: " + d.getDeptNo() + "\n";
                        allDeptData += "*****************************************\n";
                    }
                }
                allDeptData += "\n";
            }
        }

        screen.setText(allDeptData);
    }

    @Override
    public void actionPerformed(ActionEvent e) 
    {
        try 
        {
            // Add Dept
            if (e.getSource() == addDeptBtn) 
            {
                int deptNo = Integer.parseInt(deptNoField.getText());
                String deptName = deptNameField.getText();
                deptManager.addDepartment(new Department(deptNo, deptName));
                updateScreen();
                JOptionPane.showMessageDialog(this, "Department added successfully!");
            }

            // Remove Dept
            if (e.getSource() == removeDeptBtn) 
            {
                int deptNo = Integer.parseInt(deptNoField.getText());
                deptManager.removeDepartment(deptNo);
                updateScreen();
                JOptionPane.showMessageDialog(this, "Department removed successfully!");
            }

            // Add Emp
            if (e.getSource() == addEmpBtn) 
            {
                int empId = Integer.parseInt(empIdField.getText());
                String empName = empNameField.getText();
                String empPosition = empPositionField.getText();
                double empSalary = Double.parseDouble(empSalaryField.getText());
                int empDeptNo = Integer.parseInt(empDeptNoField.getText());
                Employee employee = new Employee(empId, empName, empPosition, empSalary);
                empManager.addEmployee(employee, empDeptNo);
                updateScreen();
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
            }

            // Remove Emp
            if (e.getSource() == removeEmpBtn) 
            {
                int empId = Integer.parseInt(empIdField.getText());
                int empDeptNo = Integer.parseInt(empDeptNoField.getText());
                empManager.removeEmployee(empId, empDeptNo);
                updateScreen();
                JOptionPane.showMessageDialog(this, "Employee removed successfully!");
            }

            // Update Emp
            if (e.getSource() == updateEmpBtn) 
            {
                int empId = Integer.parseInt(empIdField.getText());
                String empName = empNameField.getText();
                String empPosition = empPositionField.getText();
                double empSalary = Double.parseDouble(empSalaryField.getText());
                int empDeptNo = Integer.parseInt(empDeptNoField.getText());
                Employee updatedEmployee = new Employee(empId, empName, empPosition, empSalary);
                empManager.updateEmployee(updatedEmployee, empDeptNo);
                updateScreen();
                JOptionPane.showMessageDialog(this, "Employee updated successfully!");
            }

            // Save Data
            if (e.getSource() == saveBtn) 
            {
                FileIO.saveToFile(((DepartmentManager) deptManager).getDepartments());
                JOptionPane.showMessageDialog(this, "Data has been saved successfully!",
                        "Save Complete", JOptionPane.INFORMATION_MESSAGE);
            }

        } 
        
        catch (Exception ex) 
        {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Operation Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
