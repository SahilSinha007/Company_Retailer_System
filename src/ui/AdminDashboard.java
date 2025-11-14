package ui;

import dao.ProductDAO;
import dao.OrderDAO;
import model.Product;
import model.Order;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private final JTextField nameField, priceField, stockField;
    private final JButton addProductBtn, viewOrdersBtn, updateOrderBtn, logoutBtn;

    @SuppressWarnings("this-escape")
    public AdminDashboard(User user) {
        super("Admin Dashboard - " + user.getName());
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Product Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Price:"));
        priceField = new JTextField();
        add(priceField);

        add(new JLabel("Stock:"));
        stockField = new JTextField();
        add(stockField);

        addProductBtn = new JButton("Add Product");
        viewOrdersBtn = new JButton("View All Orders");
        updateOrderBtn = new JButton("Update Order Status");
        logoutBtn = new JButton("Logout");

        add(addProductBtn);
        add(viewOrdersBtn);
        add(updateOrderBtn);
        add(logoutBtn);

        addProductBtn.addActionListener(e -> addProduct());
        viewOrdersBtn.addActionListener(e -> viewOrders());
        updateOrderBtn.addActionListener(e -> updateOrderStatus());
        logoutBtn.addActionListener(e -> logout());

        setVisible(true);
    }

    private void addProduct() {
        try {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int stock = Integer.parseInt(stockField.getText());

            Product p = new Product(0, name, price, stock);
            ProductDAO dao = new ProductDAO();

            if (dao.addProduct(p)) {
                JOptionPane.showMessageDialog(this, "Product added!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add product!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void viewOrders() {
        OrderDAO dao = new OrderDAO();
        List<Order> list = dao.getAllOrders();

        StringBuilder sb = new StringBuilder();
        for (Order o : list) {
            sb.append("Order ID: ").append(o.getId())
              .append(" | User ID: ").append(o.getUserId())
              .append(" | Product ID: ").append(o.getProductId())
              .append(" | Qty: ").append(o.getQuantity())
              .append(" | Status: ").append(o.getStatus())
              .append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void updateOrderStatus() {
        String orderIdStr = JOptionPane.showInputDialog("Enter Order ID:");
        String newStatus = JOptionPane.showInputDialog("Enter new status (Pending/Approved/Shipped):");

        try {
            int orderId = Integer.parseInt(orderIdStr);
            OrderDAO dao = new OrderDAO();

            if (dao.updateOrderStatus(orderId, newStatus)) {
                JOptionPane.showMessageDialog(this, "Status updated!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update!");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void logout() {
        dispose();
        javax.swing.SwingUtilities.invokeLater(LoginFrame::new);
    }
}
