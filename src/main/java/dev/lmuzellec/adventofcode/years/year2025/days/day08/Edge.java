package dev.lmuzellec.adventofcode.years.year2025.days.day08;

import java.util.Objects;

public record Edge(
        Position3D a,
        Position3D b,
        double straightLineDistanceSquared
) {
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Edge(Position3D a1, Position3D b1, _))) return false;
        return Objects.equals(a, a1) && Objects.equals(b, b1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }
}
