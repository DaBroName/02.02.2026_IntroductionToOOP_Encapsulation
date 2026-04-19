package org.skypro.skyshop.info;

import java.util.ArrayList;
import java.util.List;

public class SearchEngine {
    /*
    // старое. для массива
    private Searchable[] searchables; // массив всех элементов, по которым можно искать
    private int currentSize = 0; // добавляем элементы по порядку
     */

    // Используем List вместо массива для хранения Searchable объектов
    private final List<Searchable> searchables;

    /*
    // старое для массива
    public SearchEngine(int i) {
        this.searchables = new Searchable[5];
    }
    */

    // Конструктор теперь может игнорировать размер или использовать его как начальную емкость
    public SearchEngine(int initialCapacity) {
        this.searchables = new ArrayList<>(initialCapacity);
    }

    /*
    // принимает в себя строку для поиска и возвращает 5 результатов поиска по массиву Searchable в виде массива
    // из 5 элементов.
    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int count = 0;

        for (int i = 0; i < currentSize; i++) {
            // Проверяем, содержит ли поисковая строка (searchTerm) наш запрос
            if (searchables[i].getSearchTerm().contains(query)) {
                results[count] = searchables[i];
                count++;

                // Если нашли 5 элементов — прерываем цикл
                if (count == 5) {
                    break;
                }
            }
        }
        return results;
    }

     */
    // Метод поиска: возвращает ВСЕ подходящие результаты в виде List
    public List<Searchable> search(String query) {
        List<Searchable> results = new ArrayList<>();
        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(query)) {
                results.add(item);
            }
        }
        return results;
    }

    // добавляет новый объект типа Searchable в массив поискового движка
    /*
    public void add(Searchable searchable) {
        if (currentSize < searchables.length) {
            searchables[currentSize] = searchable;
            currentSize++;
        } else {
            System.out.println("Массив поиска заполнен.");
        }
    }

     */
    // Добавление объекта в список
    public void add(Searchable searchable) {
        searchables.add(searchable);
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }

        Searchable bestMatch = null;
        int maxCount = 0;

        /*
        for (int i = 0; i < currentSize; i++) {
            String str = searchables[i].getSearchTerm();
            int count = 0;
            int index = 0;

            // алгоритм подсчета
            int indexFound = str.indexOf(search, index);
            while (indexFound != -1) {
                count++;
                index = indexFound + search.length();
                indexFound = str.indexOf(search, index);
            }

            if (count > maxCount) {
                maxCount = count;
                bestMatch = searchables[i];
            }
        }
        if (bestMatch == null) {
            throw new BestResultNotFound(search);
        }
        return bestMatch;

         */
        for (Searchable item : searchables) {
            String term = item.getSearchTerm();
            int count = 0;
            int index = 0;

            // Алгоритм подсчета вхождений
            while ((index = term.indexOf(search, index)) != -1) {
                count++;
                index += search.length();
            }

            if (count > maxCount) {
                maxCount = count;
                bestMatch = item;
            }
        }

        if (bestMatch == null) {
            throw new BestResultNotFound(search);
        }

        return bestMatch;
    }
}
