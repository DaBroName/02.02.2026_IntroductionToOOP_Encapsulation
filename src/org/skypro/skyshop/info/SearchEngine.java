package org.skypro.skyshop.info;

import java.util.*;

public class SearchEngine {
    //заменяем List на Set
    private final Set<Searchable> searchables;

    public SearchEngine(int initialCapacity) {

        this.searchables = new HashSet<>(initialCapacity);
    }

    public Set<Searchable> search(String query) {
        Comparator<Searchable> searchableComparator = (o1, o2) -> {
            int lengthCompare = Integer.compare(o2.getName().length(), o1.getName().length());
            if (lengthCompare != 0) {
                return lengthCompare;
            }

            return o1.getName().compareTo(o2.getName());
        };

        Set<Searchable> results = new TreeSet<>(searchableComparator);

        for (Searchable item : searchables) {
            if (item.getSearchTerm().contains(query)) {
                results.add(item);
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
