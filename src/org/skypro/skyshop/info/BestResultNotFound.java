package org.skypro.skyshop.info;

public class BestResultNotFound extends Exception{
    public BestResultNotFound(String query) {
        super("Для запроса " + query + " не нашлось подходящего результата.");
    }
}
