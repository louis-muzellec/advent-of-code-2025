package dev.lmuzellec.adventofcode.years.year2025.days.day02;

public record ProductIdRange(
        long first,
        long last,
        String firstId,
        String lastId
) {

    public ProductIdRange(String s) {
        var range = s.split("-");
        this(
                Long.parseLong(range[0]),
                Long.parseLong(range[1]),
                range[0],
                range[1]
        );
    }
}
