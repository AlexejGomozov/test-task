package com.example.testtask;

public enum Language {
    RU("ru"),
    EN( "en");

    private final String yandexCode;

    Language(String yandexCode) {
        this.yandexCode = yandexCode;
    }

    public String yandexCode() {
        return yandexCode;
    }
}
