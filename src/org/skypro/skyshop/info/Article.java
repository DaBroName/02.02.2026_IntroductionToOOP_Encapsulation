package org.skypro.skyshop.info;

public final class Article implements Searchable {
    private final String articleTitle;
    private final String articleText;


    public Article(String articleTitle, String articleText) {
        this.articleTitle = articleTitle;
        this.articleText = articleText;
    }

    @Override
    public String toString() {
        return "Название статьи: " + articleTitle + "\n" +
                "Текст статьи: " + articleText;
    }

    @Override
    public String getSearchTerm() {
        return this.toString();
    }

    @Override
    public String getTypeContent() {
        return "ARTICLE";
    }

    @Override
    public String getName() {
        return articleTitle;
    }
}
