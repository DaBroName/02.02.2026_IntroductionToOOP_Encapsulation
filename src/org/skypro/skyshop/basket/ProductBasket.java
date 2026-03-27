package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.SimpleProduct;

public class ProductBasket {
    /*
   Класс содержит в себе одну корзину с продуктами, которые купил один пользователь
    */
    // Массив для хранения товаров
    private final SimpleProduct[] products = new SimpleProduct[5];
    // счетчик для заполнения корзины
    private int count = 0;

    // Добавление продукта в корзину. Метод принимает объект типа Product и сохр.в массив
    public void addProductToBasket(SimpleProduct product) {
        if (count < products.length) {
            products[count] = product;
            count++;
        } else {
            System.out.println("Корзина переполнена.");
        }
    }

    // Получение общей стоимости корзины
    public int getTotalCost() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += products[i].getProductPrice();
        }
        return total;
    }

    // Метод, который печатает содержимое корзины
    public void printBasket() {
        if (count == 0) {
            System.out.println("в корзине пусто");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(products[i].getProductName() + ": " + products[i].getProductPrice());
        }
        System.out.println("Итого: " + getTotalCost());
    }

    // Метод, проверяющий продукт в корзине по имени
    public boolean containsProduct(String title) {
        for (int i = 0; i < count; i++) {
            if (products[i].getProductName().equals(title)) {
                return true;
            }
        }
        return false;
    }

    // Метод очистки корзины
    public void clearBasket() {
        for (int i = 0; i < count; i++) {
            products[i] = null; // Удаляем ссылку на объект
        }
        count = 0; // Сбрасываем счетчик в начало
    }
}