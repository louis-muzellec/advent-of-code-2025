package dev.lmuzellec.adventofcode.years.year2025.days.day08;

import java.util.Objects;

public record Position3D(
        double x,
        double y,
        double z,
        String id
) {
    public Position3D(String s) {
        var numbers = s.split(",");
        this(Double.parseDouble(numbers[0]), Double.parseDouble(numbers[1]), Double.parseDouble(numbers[2]), s);
    }

    public double straightLineDistanceSquared(Position3D p2) {
        return (p2.x - x) * (p2.x - x) +
                (p2.y - y) * (p2.y - y) +
                (p2.z - z) * (p2.z - z);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Position3D that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
