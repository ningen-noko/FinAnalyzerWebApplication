package org.github.finanalyzerwebapplication.entity;

public enum SourcesOfIncome {
    SALARY,
    FREELANCE,
    INVESTMENT,
    RENTAL,
    BUSINESS,
    OTHER;

    public static String translateToRussianLanguage(SourcesOfIncome sourcesOfIncome) {
        return switch (sourcesOfIncome) {
            case SALARY -> "Зарплата";
            case FREELANCE -> "Фриланс";
            case INVESTMENT -> "Инвестиционный доход";
            case RENTAL -> "Арендная плата";
            case BUSINESS -> "Бизнес";
            case OTHER -> "Другое";
        };
    }
}
