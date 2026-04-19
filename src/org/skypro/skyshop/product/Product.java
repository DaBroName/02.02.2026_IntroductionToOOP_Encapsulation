package org.skypro.skyshop.product;

import org.skypro.skyshop.info.Searchable;

public abstract class Product implements Searchable {
    private final String productName;

    public Product(String productName) {
        if (productName == null || productName.isBlank()){
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        this.productName = productName;
    }

    public String getProductName() {
        return productName;
    }

    // каждый наследник реализует методы:
    public abstract int getPrice();
    public abstract boolean isSpecial();

    @Override
    public String getSearchTerm() {
        return getProductName();
    }

    @Override
    public String getTypeContent() {
        return "PRODUCT";
    }

    @Override
    public String getName() {
        return getProductName();
    }

}