package model;

public class SaleItem {
    private Product product;
    private int quantitySold;
    private double unitPrice;

    public SaleItem(Product product, int quantitySold, double unitPrice) {
        this.product = product;
        this.quantitySold = quantitySold;
        this.unitPrice = unitPrice;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(int quantitySold) {
        if (quantitySold > 0) {
            this.quantitySold = quantitySold;
        }
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getSubtotal() {
        return quantitySold * unitPrice;
    }
}
