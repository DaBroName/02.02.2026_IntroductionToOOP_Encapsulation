package org.skypro.skyshop.info;

public interface Searchable {
    String getSearchTerm(); // Что ищем
    String getTypeContent(); // Тип контента
    String getName(); // Метод получения заголовка

    default String getStringRepresentation() { // Дефолтный метод для строкового представления
        return getName() + " — " + getTypeContent();
    }
}