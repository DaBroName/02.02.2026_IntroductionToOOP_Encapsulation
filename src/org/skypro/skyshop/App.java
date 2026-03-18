package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {
        // Создаем корзину
        ProductBasket basket = new ProductBasket();

        // 1. Добавление продукта в корзину
        Product coffee = new Product("Кофе", 990);
        Product tea = new Product("Чай", 470);
        Product bread = new Product("Хлеб", 100);
        Product water = new Product("Вода", 170);
        Product milk = new Product("Молоко", 430);
        Product beer = new Product("Пиво", 320);
        Product cucumbers = new Product("Огурцы", 220);

        // 2. Добавление продукта в заполненную корзину, в которой нет свободного места
        basket.addProductToBasket(water);
        basket.addProductToBasket(bread);
        basket.addProductToBasket(tea);
        basket.addProductToBasket(coffee);
        basket.addProductToBasket(milk);
        basket.addProductToBasket(beer);

        // 3. Печать содержимого корзины с несколькими товарами
        System.out.println("Содержимое корзины:");
        basket.printBasket();

        // 4. Получение стоимости корзины с несколькими товарами
        System.out.println("Стоимость корзины с несколькими товарами");
        basket.getTotalCost();

        // 5. Поиск товара, который есть в корзине
        System.out.println("Поиск воды в корзине");
        String searchIsFoundProduct = "Вода";
        boolean isFound =  basket.containsProduct(searchIsFoundProduct);
        if (isFound) {
            System.out.println("Данный товар в корзине");
        } else {
            System.out.println("Данного товара в корзине нет");
        }

        // 6. Поиск товара, которого нет в корзине
        System.out.println("Поиск огурцов в корзине");
        String searchIsNoFoundProduct = "Огурцы";
        boolean isNoFound =  basket.containsProduct(searchIsNoFoundProduct);
        if (isNoFound) {
            System.out.println("Данного товара нет в корзине");
        } else {
            System.out.println("Данного товар в корзине есть");
        }

        // 7. Очистка корзины
        System.out.println("Очистка корзины");
        basket.clearBasket();

        // 8. Печать содержимого пустой корзины
        System.out.println("Содержимое пустой корзины");
        basket.printBasket();

        // 9. Получение стоимости пустой корзины
        System.out.println("Стоимость пустой корзины");
        basket.getTotalCost();

        // 10. Поиск товара по имени в пустой корзине
        System.out.println("Поиск товара по имени в пустой корзине");
        String searchTitle = "Сыр"; // ищем несуществующий товар
        boolean isFound2 = basket.containsProduct(searchTitle);
        if (!isFound2) {
            System.out.println("Такого товара нет в корзине");
        } else {
            System.out.println("Такой товар в корзине");
        }
    }
}