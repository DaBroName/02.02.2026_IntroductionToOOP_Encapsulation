package org.skypro.skyshop.info;

public class SearchEngine {

    private Searchable[] searchables = new Searchable[0]; // массив всех элементов, по которым можно искать
    private int currentSize = 0; // добавляем элементы по порядку


    public SearchEngine(int i) {
        this.searchables = new Searchable[5];
    }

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

    // добавляет новый объект типа Searchable в массив поискового движка
    public void add(Searchable searchable) {
        if (currentSize < searchables.length) {
            searchables[currentSize] = searchable;
            currentSize++;
        } else {
            System.out.println("Массив поиска заполнен.");
        }
    }
}
