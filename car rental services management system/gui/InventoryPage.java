package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import entity.*;
import manager.Inventory;
import files.VehicleFileIO;

public class InventoryPage implements ActionListener {

    JFrame frame = new JFrame("Inventory Management");
    Font font15 = new Font("Cambria", Font.BOLD, 15);

    JLabel typeLabel, idLabel, modelLabel, rentHourLabel, rentCostLabel, customerNameLabel, customerPhoneLabel;
    JTextField typeField, idField, modelField, rentHourField, rentCostField, customerNameField, customerPhoneField;

    JButton addBtn, removeBtn, saveBtn;
    JTextArea screen;

    Inventory inventory = new Inventory(500);

    public InventoryPage() {
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setIconImage(new ImageIcon("./images/icon.png").getImage());

      
        VehicleFileIO.loadFromFile(inventory);

        JLabel welcomeLabel = new JLabel("Vehicle Rental Service Management System");
        welcomeLabel.setBounds(10, 10, 400, 30);
        welcomeLabel.setFont(font15);
        welcomeLabel.setOpaque(true);
        welcomeLabel.setBackground(new Color(84, 253, 218));
        welcomeLabel.setForeground(Color.RED);
        frame.add(welcomeLabel);

        int x = 10, y = 60, w = 120, h = 30, xGap = 10, yGap = 10;
        
		
		typeLabel = createLabel(x,y,w,h,"Type");
        typeField = createTextField(x+w+xGap,y,w,h,"");
        y += h+yGap;
 
        idLabel = createLabel(x, y, w, h, "ID");
        idField = createTextField(x + w + xGap, y, w, h, "");
        y += h + yGap;

        modelLabel = createLabel(x, y, w, h, "Model");
        modelField = createTextField(x + w + xGap, y, w, h, "");
        y += h + yGap;

        rentHourLabel = createLabel(x, y, w, h, "Rent Hour");
        rentHourField = createTextField(x + w + xGap, y, w, h, "");
        y += h + yGap;

        rentCostLabel = createLabel(x, y, w, h, "Rent Cost");
        rentCostField = createTextField(x + w + xGap, y, w, h, "");
        y += h + yGap;

        customerNameLabel = createLabel(x, y, w, h, "Customer Name");
        customerNameField = createTextField(x + w + xGap, y, w, h, "");
        y += h + yGap;

        customerPhoneLabel = createLabel(x, y, w, h, "Customer Phone");
        customerPhoneField = createTextField(x + w + xGap, y, w, h, "");
        y += h + yGap;

        addBtn = createButton(x, y, 250, h, "Add");
        addBtn.setBackground(Color.GREEN);
        y += h + yGap;

        removeBtn = createButton(x, y, 250, h, "Remove");
        removeBtn.setBackground(Color.RED);
        removeBtn.setForeground(Color.WHITE);
        y += h + yGap;

        saveBtn = createButton(x, y, 250, h, "Save");
        saveBtn.setBackground(Color.YELLOW);
        saveBtn.setForeground(Color.BLACK);

        screen = new JTextArea();
        screen.setFont(font15);
        screen.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(screen);
        scrollPane.setBounds(300, 40, 450, 500);
        frame.add(scrollPane);

        updateScreen();

        frame.setVisible(true);
    }

    JLabel createLabel(int x, int y, int w, int h, String text) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, w, h);
        label.setFont(font15);
		
        label.setForeground(Color.BLACK);
        frame.add(label);
        return label;
    }

    JTextField createTextField(int x, int y, int w, int h, String text) {
        JTextField field = new JTextField(text);
        field.setBounds(x, y, w, h);
        field.setFont(font15);
        frame.add(field);
        return field;
    }

    JButton createButton(int x, int y, int w, int h, String text) {
        JButton button = new JButton(text);
        button.setBounds(x, y, w, h);
        button.setFont(font15);
        button.addActionListener(this);
        frame.add(button);
        return button;
    }

    void updateScreen() {
        Vehicle[] vehicles = inventory.getAll();
        StringBuilder allData = new StringBuilder();
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i] != null) {
                allData.append(i).append(". ").append(vehicles[i].toString()).append("\n");
            }
        }
        screen.setText(allData.toString());
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addBtn) {
            if (!idField.getText().isEmpty() &&
                !modelField.getText().isEmpty() &&
                !rentHourField.getText().isEmpty() &&
                !rentCostField.getText().isEmpty() &&
                !customerNameField.getText().isEmpty() &&
                !customerPhoneField.getText().isEmpty()) {
                try {
                    String type = "Car"; 
                    String id = idField.getText().trim();
                    String model = modelField.getText().trim();
                    int hours = Integer.parseInt(rentHourField.getText().trim());
                    double cost = Double.parseDouble(rentCostField.getText().trim());
                    String customerName = customerNameField.getText().trim();
                    String customerPhone = customerPhoneField.getText().trim();


                    inventory.addVehicleAtFirstEmpty(new Car(id, model, hours, cost, customerName, customerPhone));

                    updateScreen();
                    JOptionPane.showMessageDialog(frame, "New Vehicle Added.");

                    idField.setText("");
                    modelField.setText("");
                    rentHourField.setText("");
                    rentCostField.setText("");
                    customerNameField.setText("");
                    customerPhoneField.setText("");

                }
				catch (Exception e) 
				{
                    JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
                }
            } 
			else
				{
                JOptionPane.showMessageDialog(frame, "Please fill all fields!");
            }
        } 
		else if (ae.getSource() == removeBtn) 
		{
            String id = JOptionPane.showInputDialog(frame, "Enter Vehicle ID to Remove:");
            if (id != null && !id.trim().isEmpty()) 
			{
                inventory.removeVehicleById(id.trim());
                updateScreen();
            }
        } 
		else if (ae.getSource() == saveBtn) 
		{
            int option = JOptionPane.showConfirmDialog(frame, "Are You Sure to Save?");
            if (option == JOptionPane.YES_OPTION)
				{
                VehicleFileIO.writeInFile(inventory);
                JOptionPane.showMessageDialog(frame, "Inventory Saved Successfully.");
                }
        }
    }

    
}