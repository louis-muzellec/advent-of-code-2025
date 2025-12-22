package dev.lmuzellec.adventofcode.years.year2025.days.day01.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day01.Day01;
import dev.lmuzellec.adventofcode.years.year2025.days.day01.Rotation;

import java.util.List;

@Part(2)
public class Part2 implements Day01<Long> {

    static final int STARTING_POINT = 50;
    static final int ZERO = 0;
    static final int MAXIMUM_POINT = 100;

    private Long pointing_at_zero = 0L;
    private int current = STARTING_POINT;

    @Override
    public Long solve(List<Rotation> input) {
        for (var rotation : input) {
            for (var step = 0; step < rotation.distance(); step++) {
                if (rotation.ascendant()) {
                    current++;
                } else {
                    current--;
                }
                current %= MAXIMUM_POINT;
                if (current == ZERO) {
                    pointing_at_zero++;
                }
            }
        }

        return pointing_at_zero;
    }
}
