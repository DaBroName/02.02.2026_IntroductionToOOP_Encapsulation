package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ProductBasket {
    /*
    // Класс содержит в себе одну корзину с продуктами, которые купил один пользователь
    // Массив для хранения товаров
    private final Product[] products = new Product[5];
    // Используем ArrayList вместо массива. ДЗ Java Collections Framework: List
    */

    private final List<Product> products = new ArrayList<>();

    // Счетчик для заполнения корзины. Если исп. ArrayList, то счетчик не нужен
    // private int count = 0;

    /*
    // Добавление продукта в корзину. Метод принимает объект типа Product и сохр.в массив
        public void addProductToBasket(Product product) {
        if (count < products.length) {
            products[count] = product;
            count++;
        } else {
            System.out.println("Корзина переполнена.");
        }
    }
     */
    // Изменяем метод addProductToBasket. Список растет сам и проверка на размер не нужна
    public void addProductToBasket(Product product) {
        products.add(product);
    }

    /*
    // Получение общей стоимости корзины
    // ArrayList, счетчика нет
        public int getTotalCost() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += products.get(i).getPrice();
        }
        return total;
    }
     */
    // Получение общей стоимости корзины через цикл for-each, вместо индекса i
    public int getTotalCost() {
        int total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    /*
    // Метод, который печатает содержимое корзины
    // Старый, исп. счетчик
    public void printBasket() {
        if (count == 0) {
            System.out.println("корзина пустая");
            return;
        }

        int specialCount = 0;
        for (int i = 0; i < count; i++) {
            System.out.println(products.get(i).toString());
            if (products.get(i).isSpecial()) {
                specialCount++;
            }
        }

        System.out.println("Итого: " + getTotalCost()); // Используем готовый метод
        System.out.println("Специальных товаров: " + specialCount);
    }
    */
    public void printBasket() {
        if (products.isEmpty()) { // Используем метод списка isEmpty()
            System.out.println("корзина пуста");
            return;
        }
        int specialCount = 0;
        for (Product product : products) {
            System.out.println(product.toString());
            if (product.isSpecial()) {
                specialCount++;
            }
        }
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    /*
    // Метод, проверяющий продукт в корзине по имени
    public boolean containsProduct(String title) {
        for (int i = 0; i < count; i++) {
            if (products.get(i).getProductName().equals(title)) {
                return true;
            }
        }
        return false;
    }
    */
    public boolean containsProduct(String title) {
        for (Product product : products) {
            if (product.getProductName().equals(title)) {
                return true;
            }
        }
        return false;
    }

    /*
    // Метод очистки корзины
    public void clearBasket() {
        for (int i = 0; i < count; i++) {
            products.set(i, null); // Удаляем ссылку на объект
        }
        count = 0; // Сбрасываем счетчик в начало
    }
     */
    public void clearBasket() {
        products.clear();
    }

    // Метод удаления продукта по имени в корзине. Исп. итератор
    public List<Product> removedProductByName(String name) {
        List<Product> removedProducts = new ArrayList<>();

        Iterator<Product> iterator = products.iterator();

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getProductName().equals(name)) {
                removedProducts.add(product); // Добавляем в список удаленных
                iterator.remove();            // Удаляем из корзины
            }
        }
        return removedProducts;
    }
}