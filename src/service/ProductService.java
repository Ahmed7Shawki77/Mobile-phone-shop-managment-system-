package service;

import model.Product;
import java.util.ArrayList;

public class ProductService {

    private ArrayList<Product> products;

    public ProductService() {
        products = new ArrayList<>();
    }

    public Product findProductById(String id) {

        for (Product product : products) {

            if (product.getId().equals(id)) {
                return product;
            }
        }

        return null;
    }

    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public void addProduct(Product product) {

        if (product != null) {
            products.add(product);
        }
    }
}
