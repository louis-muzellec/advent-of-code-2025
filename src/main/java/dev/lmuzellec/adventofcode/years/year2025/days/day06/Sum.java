package dev.lmuzellec.adventofcode.years.year2025.days.day06;

import java.util.List;

public class Sum implements Operation {
    @Override
    public Long apply(List<Long> numbers) {
        return numbers.stream().reduce(0L, Long::sum);
    }
}
