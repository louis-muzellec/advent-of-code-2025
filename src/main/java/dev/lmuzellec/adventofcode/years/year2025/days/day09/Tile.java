package dev.lmuzellec.adventofcode.years.year2025.days.day09;

public record Tile(
        Long x,
        Long y
) {
    public Tile(String s) {
        var line = s.split(",");
        this(Long.parseLong(line[0]), Long.parseLong(line[1]));
    }

    public Long area(Tile other) {
        var height = Math.abs(other.y - y) + 1;
        var width = Math.abs(other.x - x) + 1;

        return height * width;
    }
}
