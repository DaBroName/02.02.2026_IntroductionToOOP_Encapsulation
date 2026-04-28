package org.skypro.skyshop.info;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    // Используем List вместо массива для хранения Searchable объектов
    private final List<Searchable> searchables;

    // Конструктор теперь может игнорировать размер или использовать его как начальную емкость
    public SearchEngine(int initialCapacity) {
        this.searchables = new ArrayList<>(initialCapacity);
    }

    // Метод поиска: возвращает отсортированную мап
    public Map<String, Searchable> search(String query) {
        // TreeMap автоматически сортирует элементы по ключу (в нашем случае по имени алфавиту)
        Map<String, Searchable> results = new TreeMap<>();

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(query)) {
                // Ключ — имя (getName), значение — сам объект
                results.put(item.getName(), item);
            }
        }
        return results;
    }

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
