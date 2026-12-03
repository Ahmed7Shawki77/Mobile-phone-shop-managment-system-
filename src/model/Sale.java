package model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Sale {
    private String saleId;
    private Customer customer;
    private LocalDateTime dateTime;
    private ArrayList<SaleItem> items;

    public Sale(String saleId, Customer customer) {
        this.saleId = saleId;
        this.customer = customer;
        this.dateTime = LocalDateTime.now();
        this.items = new ArrayList<>();
    }

    public String getSaleId() {
        return saleId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public ArrayList<SaleItem> getItems() {
        return new ArrayList<>(items);
    }

    public void addItem(SaleItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public double getTotal() {
        double total = 0;
        for (SaleItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }
}
