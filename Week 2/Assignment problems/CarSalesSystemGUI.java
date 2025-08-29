import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// Car Class
class Car {
    private String model;
    private String manufacturer;
    private int modelYear;
    private double price;
    private int kmDriven;
    private boolean isSold;

    public Car(String model, String manufacturer, int modelYear, double price, int kmDriven) {
        this.model = model;
        this.manufacturer = manufacturer;
        this.modelYear = modelYear;
        this.price = price;
        this.kmDriven = kmDriven;
        this.isSold = false;
    }

    public String getModel() {
        return model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getModelYear() {
        return modelYear;
    }

    public double getPrice() {
        return price;
    }

    public int getKmDriven() {
        return kmDriven;
    }

    public boolean isSold() {
        return isSold;
    }

    public void sell() {
        this.isSold = true;
    }
}

// CarInventory Class
class CarInventory {
    private ArrayList<Car> cars;

    public CarInventory() {
        cars = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public ArrayList<Car> getAvailableCars() {
        ArrayList<Car> availableCars = new ArrayList<>();
        for (Car car : cars) {
            if (!car.isSold()) {
                availableCars.add(car);
            }
        }
        return availableCars;
    }

    public void sellCar(Car car) {
        car.sell();
    }
}

// CarSalesSystemGUI
public class CarSalesSystemGUI extends JFrame {
    private CarInventory inventory;
    private JTable carTable;
    private DefaultTableModel tableModel;

    public CarSalesSystemGUI() {
        inventory = new CarInventory();
        setTitle("Car Sales System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table to display cars
        tableModel = new DefaultTableModel(new String[]{"Model", "Manufacturer", "Model Year", "Price", "KM Driven", "Status"}, 0);
        carTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(carTable);
        add(tableScroll, BorderLayout.CENTER);

        // Panel for actions
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new GridLayout(1, 2));
        JButton addButton = new JButton("Add Car");
        addButton.addActionListener(new AddCarListener());
        actionPanel.add(addButton);

        JButton sellButton = new JButton("Sell Car");
        sellButton.addActionListener(new SellCarListener());
        actionPanel.add(sellButton);

        add(actionPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Car car : inventory.getAvailableCars()) {
            tableModel.addRow(new Object[]{
                    car.getModel(),
                    car.getManufacturer(),
                    car.getModelYear(),
                    car.getPrice(),
                    car.getKmDriven(),
                    car.isSold() ? "Sold" : "Available"
            });
        }
    }

    private class AddCarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String model = JOptionPane.showInputDialog("Enter Car Model:");
            String manufacturer = JOptionPane.showInputDialog("Enter Manufacturer:");
            int modelYear = Integer.parseInt(JOptionPane.showInputDialog("Enter Model Year:"));
            double price = Double.parseDouble(JOptionPane.showInputDialog("Enter Price:"));
            int kmDriven = Integer.parseInt(JOptionPane.showInputDialog("Enter KM Driven:"));

            inventory.addCar(new Car(model, manufacturer, modelYear, price, kmDriven));
            refreshTable();
        }
    }

    private class SellCarListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = carTable.getSelectedRow();
            if (selectedRow >= 0) {
                String model = (String) tableModel.getValueAt(selectedRow, 0);
                for (Car car : inventory.getAvailableCars()) {
                    if (car.getModel().equals(model)) {
                        inventory.sellCar(car);
                        break;
                    }
                }
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(null, "Please select a car to sell.");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CarSalesSystemGUI gui = new CarSalesSystemGUI();
            gui.setVisible(true);
        });
    }
}
