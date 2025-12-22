package dev.lmuzellec.adventofcode.years.year2025.days.day05;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public record IngredientRangesAndIds(
        List<IngredientRange> ranges,
        List<Long> ingredientIds
) {
    public IngredientRangesAndIds(Stream<String> stringStream) {
        var ranges = new ArrayList<IngredientRange>();
        var ingredientIds = new ArrayList<Long>();

        var rangeInput = true;
        for (var string : stringStream.toList()) {
            if ("".equals(string)) {
                rangeInput = false;
                continue;
            }
            if (rangeInput) {
                ranges.add(new IngredientRange(string));
            } else {
                ingredientIds.add(Long.parseLong(string));
            }
        }

        this(ranges, ingredientIds);
    }
}
