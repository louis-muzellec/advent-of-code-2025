package dev.lmuzellec.adventofcode.years.year2025.days.day05;

public record IngredientRange(
        Long from,
        Long to
) {
    public IngredientRange(String s) {
        var splitedString = s.split("-");
        var from = Long.parseLong(splitedString[0]);
        var to = Long.parseLong(splitedString[1]);
        this(from, to);
    }

    public boolean inRange(Long ingredientId) {
        return from <= ingredientId && ingredientId <= to;
    }
}
