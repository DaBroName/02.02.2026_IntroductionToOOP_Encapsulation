package org.skypro.skyshop.product;

public abstract class Product {
    private final String productName;

    public Product(String productName) {
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    // каждый наследник реализует методы:
    public abstract int getPrice();
    public abstract boolean isSpecial();
}