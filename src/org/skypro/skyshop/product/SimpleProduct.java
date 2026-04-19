package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private final int productPrice;

    public SimpleProduct(String productName, int productPrice) {
        // передаем данные в конструктор родителя
        super(productName);

        if (productPrice <= 0) {
            throw new IllegalArgumentException("Цена продукта должна быть больше 0");
        }
        this.productPrice = productPrice;
    }

    @Override
    public int getPrice() {
        return productPrice;
    }

    @Override
    public boolean isSpecial() {
        return false; // не относится к данному классу
    }

    @Override
    public String toString() {
        return getProductName() + ": " + getPrice();
    }
}