package ui;

import dao.ProductDAO;
import dao.OrderDAO;
import model.Product;
import model.Order;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RetailerDashboard extends JFrame {
    
    private static final long serialVersionUID = 1L;

    private final User user;
    private final JComboBox<String> productDropdown;
    private final JTextField qtyField;
    private final JButton orderBtn, historyBtn, logoutBtn;
    
    @SuppressWarnings("this-escape")
    public RetailerDashboard(User user) {
        super("Retailer Dashboard - " + user.getName());
        this.user = user;
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2));

        ProductDAO productDAO = new ProductDAO();
        List<Product> products = productDAO.getAllProducts();

        add(new JLabel("Select Product:"));
        productDropdown = new JComboBox<>();

        for (Product p : products) {
            productDropdown.addItem(p.getId() + " - " + p.getName());
        }
        add(productDropdown);

        add(new JLabel("Quantity:"));
        qtyField = new JTextField();
        add(qtyField);

        orderBtn = new JButton("Place Order");
        historyBtn = new JButton("View History");
        logoutBtn = new JButton("Logout");

        add(orderBtn);
        add(historyBtn);
        add(logoutBtn);

        orderBtn.addActionListener(e -> placeOrder());
        historyBtn.addActionListener(e -> showHistory());
        logoutBtn.addActionListener(e -> logout());

        setVisible(true);
    }

    private void placeOrder() {
        try {
            String selectedItem = (String) productDropdown.getSelectedItem();
            int productId = Integer.parseInt(selectedItem.split(" - ")[0]);
            int quantity = Integer.parseInt(qtyField.getText());

            Order order = new Order(0, user.getId(), productId, quantity, "Pending");
            OrderDAO orderDAO = new OrderDAO();

            boolean success = orderDAO.placeOrder(order);

            if (success) {
                JOptionPane.showMessageDialog(this, "Order placed successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Order failed!");
            }

        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void showHistory() {
        OrderDAO dao = new OrderDAO();
        List<Order> orders = dao.getUserOrders(user.getId());

        StringBuilder sb = new StringBuilder();
        for (Order o : orders) {
            sb.append("Order ID: ").append(o.getId())
              .append(" | Product ID: ").append(o.getProductId())
              .append(" | Qty: ").append(o.getQuantity())
              .append(" | Status: ").append(o.getStatus())
              .append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void logout() {
        dispose();
        javax.swing.SwingUtilities.invokeLater(LoginFrame::new);
    }
}
