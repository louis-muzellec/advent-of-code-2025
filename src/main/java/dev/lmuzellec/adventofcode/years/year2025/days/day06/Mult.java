package dev.lmuzellec.adventofcode.years.year2025.days.day06;

import java.util.List;

public class Mult implements Operation {
    @Override
    public Long apply(List<Long> numbers) {
        return numbers.stream().reduce(1L, (a, b) -> a * b);
    }
}
