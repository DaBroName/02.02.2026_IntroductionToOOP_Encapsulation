package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    // Ключ — имя товара, значение — список товаров с этим именем
    private final Map<String, List<Product>> products = new HashMap<>();

    // Добавление продукта
    public void addProductToBasket(Product product) {
        products.computeIfAbsent(product.getProductName(), k -> new ArrayList<>()).add(product);
    }

    // Получение общей стоимости корзины
    public int getTotalCost() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    // Метод печати содержимого корзины
    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("корзина пуста");
            return;
        }

        // Печатаем все товары в корзине, используя forEach
        products.values().stream()
                .flatMap(Collection::stream)
                .forEach(product -> System.out.println(product));

        // Считаем количество специальных продуктов
        long specialCount = products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();

        System.out.println("Количество специальных товаров: " + specialCount);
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