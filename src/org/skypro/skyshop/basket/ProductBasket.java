package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    // Ключ — имя товара, значение — список товаров с этим именем
    private final Map<String, List<Product>> products = new HashMap<>();

    // Добавление продукта
    public void addProductToBasket(Product product) {
        String name = product.getProductName();
        // Если такого имени еще нет, создаем новый список, иначе добавляем в существующий
        products.computeIfAbsent(name, k -> new ArrayList<>()).add(product);
    }

    // Получение общей стоимости корзины
    public int getTotalCost() {
        int total = 0;
        // Перебираем все списки в значениях Map, а затем продукты в них
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                total += product.getPrice();
            }
        }
        return total;
    }

    // Метод печати содержимого корзины
    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("корзина пуста");
            return;
        }

        int specialCount = 0;
        // Вложенный цикл для обхода всех продуктов во всех списках
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                System.out.println(product.toString());
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }
        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    // Проверка наличия продукта по имени
    public boolean containsProduct(String title) {
        return products.containsKey(title);
    }

    // Очистка корзины
    public void clearBasket() {
        products.clear();
    }

    // Удаление продукта по имени
    public List<Product> removedProductByName(String name) {
        List<Product> removedList = products.remove(name);

        // Если по этому ключу ничего не было, возвращаем пустой список
        return (removedList != null) ? removedList : new ArrayList<>();
    }
}