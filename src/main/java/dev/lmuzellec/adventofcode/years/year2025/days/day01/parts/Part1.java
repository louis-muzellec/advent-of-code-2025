package dev.lmuzellec.adventofcode.years.year2025.days.day01.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day01.Day01;
import dev.lmuzellec.adventofcode.years.year2025.days.day01.Rotation;

import java.util.List;

@Part(1)
public class Part1 implements Day01<Long> {

    static final int STARTING_POINT = 50;
    static final int ZERO = 0;
    static final int MAXIMUM_POINT = 100;

    private Long left_pointing_at_zero = 0L;
    private int current = STARTING_POINT;

    @Override
    public Long solve(List<Rotation> input) {
        for (var rotation : input) {
            if (rotation.ascendant()) {
                current += rotation.distance();
            } else {
                current -= rotation.distance();
            }
            current %= MAXIMUM_POINT;
            if (current == ZERO) {
                left_pointing_at_zero++;
            }
        }

        return left_pointing_at_zero;
    }
}
