package dev.lmuzellec.adventofcode.years.year2025.days.day06;

import java.util.ArrayList;
import java.util.List;

public record Problem(
        List<Long> numbers,
        Operation operation
) {
    public Problem(Operation operation) {
        this(new ArrayList<>(), operation);
    }

    public void addNumber(long number) {
        this.numbers.add(number);
    }

    public Long solve() {
        return operation().apply(this.numbers);
    }
}
