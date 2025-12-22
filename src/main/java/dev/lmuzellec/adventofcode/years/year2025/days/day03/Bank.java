package dev.lmuzellec.adventofcode.years.year2025.days.day03;

import java.util.ArrayList;
import java.util.List;

public record Bank(
        List<Long> joltages
) {
    public Bank(String s) {
        var joltages = new ArrayList<Long>();
        for (char c : s.toCharArray()) {
            var numeral = (long) Character.getNumericValue(c);
            joltages.add(numeral);
        }
        this(joltages);
    }
}
