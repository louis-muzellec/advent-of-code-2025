package dev.lmuzellec.adventofcode.years.year2025.days.day01;

public record Rotation(boolean ascendant, int distance) {
    private static final Character ASCENDANT = 'R';

    public Rotation(String s) {
        this(
                ASCENDANT.equals(s.charAt(0)),
                Integer.parseInt(s.substring(1))
        );
    }
}
