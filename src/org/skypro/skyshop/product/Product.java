package org.skypro.skyshop.product;

public class Product {
    private final String productName;
    private final int productPrice;

    public Product(String productName, int productPrise) {
        this.productName = productName;
        this.productPrice = productPrise;
    }

    public String getProductName() {
        return productName;
    }

    public int getProductPrice() {
        return productPrice;
    }
}