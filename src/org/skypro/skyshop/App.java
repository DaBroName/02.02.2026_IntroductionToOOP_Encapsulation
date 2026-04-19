package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.info.Article;
import org.skypro.skyshop.info.BestResultNotFound;
import org.skypro.skyshop.info.SearchEngine;
import org.skypro.skyshop.info.Searchable;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.List;

public class App {
    public static void main(String[] args) {

        System.out.println("Тестирование проверки данных");

        // Проверка на пустое имя в классе Product
        try {
            Product errorName = new SimpleProduct("   ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка, Имя: " + e.getMessage());
        }

        // 2. Проверка на отрицательную цену в классе SimpleProduct
        try {
            Product errorPrice = new SimpleProduct("Телефон", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка, Цена: " + e.getMessage());
        }

        // 3. Проверка на некорректную скидку в классе DiscountedProduct
        try {
            Product errorDiscount = new DiscountedProduct("Кофе", 990, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка (скидка): " + e.getMessage());
        }

        System.out.println("Конец тестирования");

        // Создаем корзину
        ProductBasket basket = new ProductBasket();

        // 1. Добавление продукта в корзину
        Product coffee = new SimpleProduct("Кофе", 990); // Обычный товар
        Product tea = new SimpleProduct("Чай", 470); // Обычный товар
        Product bread = new SimpleProduct("Хлеб", 100); // Обычный товар
        Product water = new DiscountedProduct("Вода", 170, 15); // Товар со скидкой
        Product beer = new DiscountedProduct("Пиво", 320, 10); // Товар со скидкой
        Product milk = new FixPriceProduct("Молоко"); // Товар с фиксированной ценой. 500
        // Product cucumbers = new SimpleProduct("Огурцы", 220);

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
        boolean isFound = basket.containsProduct(searchIsFoundProduct);
        if (isFound) {
            System.out.println("Данный товар в корзине");
        } else {
            System.out.println("Данного товара в корзине нет");
        }

        // 6. Поиск товара, которого нет в корзине
        System.out.println("Поиск огурцов в корзине");
        String searchIsNoFoundProduct = "Огурцы";
        boolean isNoFound = basket.containsProduct(searchIsNoFoundProduct);
        if (isNoFound) {
            System.out.println("Товар найден");
        } else {
            System.out.println("Данного товар в корзине нет");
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

        // Создаем поисковой движок на 5 элементов
        SearchEngine searchEngine = new SearchEngine(5);

        // Создаем статьи
        Article fruitInfo = new Article("О фруктах", "Яблоко и банан очень полезны.");
        Article dairyInfo = new Article("О молоке", "Иногда пучит");

        // Добавляем в движок поиска
        searchEngine.add(coffee);
        searchEngine.add(tea);
        searchEngine.add(bread);
        searchEngine.add(water);
        searchEngine.add(beer);
        searchEngine.add(milk);
        searchEngine.add(fruitInfo);
        searchEngine.add(dairyInfo);


        /*
        // результат сохраняем в массив
        Searchable[] results = searchEngine.search("Чай");

        // сохранение результата в список
        List<Searchable> results = searchEngine.search("Чай");
        for (Searchable result : results) {
            System.out.println(result.getStringRepresentation());
        }
         */
        // 1. Выполняем поиск (теперь возвращается List вместо массива)
        System.out.println("Результаты поиска для запроса Чай ");
        List<Searchable> results = searchEngine.search("Чай");

        /*
        // Вывод результатов
        for (Searchable result : results) {
            if (result != null) {
                System.out.println(result.getSearchTerm() + " [" + result.getTypeContent() + "]");
            }
        }

         */
        // 2. Печать результатов
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
        } else {
            for (Searchable result : results) {
                System.out.println(result.getSearchTerm() + " [" + result.getTypeContent() + "]");
            }
        }

        /*
        System.out.println("Демонстрация поиска");
        // если объект существует
        try {
            Searchable bestMatch = searchEngine.findBestMatch("Чай");
            System.out.println("Лучшее совпадение для 'Чай':");
            System.out.println(bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

         */
        // 3. Демонстрация поиска лучшего совпадения
        System.out.println("\nДемонстрация поиска лучшего совпадения:");

        // Если объект существует
        try {
            Searchable bestMatch = searchEngine.findBestMatch("Чай");
            System.out.println("Лучшее совпадение для Чай ");
            System.out.println(bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println(e.getMessage());
        }

        // если объекта не существует
        try {
            System.out.println("\nПоиск несуществующего товара 'Смартфон':");
            Searchable noMatch = searchEngine.findBestMatch("Смартфон");
            System.out.println(noMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("Тестирование удаления продукта");

        // 1. Удалить существующий продукт из корзины (например, Чай)
        System.out.println("Удаление чая:");
        String productToRemove = "Чай";
        System.out.println("Удаляем из корзины: " + productToRemove);
        List<Product> removedList = basket.removedProductByName(productToRemove);

        // 2. Вывести удаленные продукты на экран
        if (!removedList.isEmpty()) {
            System.out.println("Удаленные продукты:");
            for (Product p : removedList) {
                System.out.println(p);
            }
        }

        // 3. Вывести содержимое корзины
        System.out.println("\nСодержимое корзины после удаления:");
        basket.printBasket();

        // 4. Удалить несуществующий продукт (например, "Шоколад")
        String missingProduct = "Шоколад";
        System.out.println("\nУдаляем несуществующий продукт: " + missingProduct);
        List<Product> removedEmptyList = basket.removedProductByName(missingProduct);

        // 5. Проверить, что список удаленных продуктов пустой
        if (removedEmptyList.isEmpty()) {
            System.out.println("Список пуст");
        }

        // 6. Вывести содержимое корзины на экран
        System.out.println("\nИтоговое содержимое корзины:");
        basket.printBasket();

    }
}