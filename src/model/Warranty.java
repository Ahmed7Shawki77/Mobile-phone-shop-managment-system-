package model;

import java.time.LocalDate;

public class Warranty {
    private String warrantyId;
    private Product product;
    private Customer customer;
    private LocalDate startDate;
    private LocalDate endDate;
    private String coverageDetails;

    public Warranty(String warrantyId, Product product, Customer customer,
                    LocalDate startDate, LocalDate endDate,
                    String coverageDetails) {
        this.warrantyId = warrantyId;
        this.product = product;
        this.customer = customer;
        this.startDate = startDate;
        this.endDate = endDate;
        this.coverageDetails = coverageDetails;
    }

    public String getWarrantyId() {
        return warrantyId;
    }

    public Product getProduct() {
        return product;
    }

    public Customer getCustomer() {
        return customer;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getCoverageDetails() {
        return coverageDetails;
    }

    public boolean isActive() {
        LocalDate today = LocalDate.now();
        return !today.isBefore(startDate) && !today.isAfter(endDate);
    }
}
