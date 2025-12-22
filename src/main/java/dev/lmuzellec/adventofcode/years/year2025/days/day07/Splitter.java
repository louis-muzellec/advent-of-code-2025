package dev.lmuzellec.adventofcode.years.year2025.days.day07;

import java.util.Objects;

public record Splitter(
        Integer x,
        Integer y
) {
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Splitter(Integer x1, Integer y1))) return false;
        return Objects.equals(x, x1) && Objects.equals(y, y1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
