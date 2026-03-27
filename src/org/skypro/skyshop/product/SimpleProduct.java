package org.skypro.skyshop.product;

public class SimpleProduct extends Product {

    private final int productPrice;

    public SimpleProduct(String productName, int productPrice) {
        // передаем данные в конструктор родителя
        super(productName);
        this.productPrice = productPrice;
    }

    @Override
    public int getProductPrice() {
        return productPrice;
    }
}
