package org.github.finanalyzerwebapplication.entity;

public enum FrequencyOfIncome {
    ONCE,
    WEEKLY,
    MONTHLY,
    QUARTERLY,
    YEARLY;

    public static String translateToRussianLanguage(FrequencyOfIncome frequencyOfIncome) {
        return switch (frequencyOfIncome) {
            case ONCE -> "Однократно";
            case WEEKLY -> "Еженедельно";
            case MONTHLY -> "Ежемесячно";
            case QUARTERLY -> "Ежеквартально";
            case YEARLY -> "Ежегодно";
        };
    }
}
