package dev.lmuzellec.adventofcode.years.year2025.days.day05.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day05.Day05;
import dev.lmuzellec.adventofcode.years.year2025.days.day05.IngredientRange;
import dev.lmuzellec.adventofcode.years.year2025.days.day05.IngredientRangesAndIds;

import java.util.ArrayList;
import java.util.Comparator;

@Part(2)
public class Part2 implements Day05<Long> {
    @Override
    public Long solve(IngredientRangesAndIds input) {
        var sortedRanges = new ArrayList<>(input.ranges());

        sortedRanges.sort(Comparator.comparing(IngredientRange::from));

        var validRanges = new ArrayList<IngredientRange>();

        for (var range : sortedRanges) {
            if (validRanges.isEmpty() || !validRanges.getLast().inRange(range.from())) {
                validRanges.add(range);
            } else {
                var lastRange = validRanges.getLast();
                validRanges.set(
                        validRanges.size() - 1,
                        new IngredientRange(
                                lastRange.from(),
                                Math.max(lastRange.to(), range.to())
                        )
                );
            }
        }

        var count = 0L;

        for (var validRange : validRanges) {
            count += validRange.to() - validRange.from() + 1;
        }

        return count;
    }
}
