package gui;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Mobile Phone Shop Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Products", new ProductsPanel());
        tabs.addTab("Stock", new StockPanel());
        tabs.addTab("Sales", new SalesPanel());
        tabs.addTab("Customers", new CustomersPanel());
        tabs.addTab("Users", new UsersPanel());
        tabs.addTab("Warranty", new WarrantyPanel());
        tabs.addTab("Reports", new ReportsPanel());

        add(tabs, BorderLayout.CENTER);
    }
}
