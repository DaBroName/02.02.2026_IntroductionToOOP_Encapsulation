package org.skypro.skyshop.info;

public class SearchEngine {

    private Searchable[] searchables; // массив всех элементов, по которым можно искать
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

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }

        Searchable bestMatch = null;
        int maxCount = 0;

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
    }
}
