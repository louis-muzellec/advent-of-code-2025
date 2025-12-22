package dev.lmuzellec.adventofcode.years.year2025.days.day10.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day10.Day10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Part(2)
public class Part2 implements Day10 {
    private final Pattern actionPattern = Pattern.compile("\\(([\\d,]*)\\)");
    private final Pattern joltagePattern = Pattern.compile("\\{([\\d,]*)}");

    @Override
    public Long solve(List<String> input) {
        var sum = 0L;

        for (var line : input) {
            sum += minimumButtonPresses(line);
        }

        return sum;
    }

    private Integer minimumButtonPresses(String input) {
        var joltages = joltages(input);
        var actions = actions(input);

        return 0;
    }

    private List<Integer> joltages(String input) {
        Matcher matcher = joltagePattern.matcher(input);
        if (!matcher.find()) {
            throw new IllegalArgumentException();
        }
        return Arrays.stream(matcher.group(1).split(",")).map(Integer::parseInt).toList();
    }

    private List<Integer> actions(String input) {
        Matcher matcher = actionPattern.matcher(input);
        List<Integer> actions = new ArrayList<>();
        while (matcher.find()) {
            actions.add(action(matcher.group(1)));
        }
        return actions;
    }

    private Integer action(String actions) {
        var numbers = actions.split(",");
        var representation = 0;
        for (var number : numbers) {
            representation |= (1 << Integer.parseInt(number));
        }
        return representation;
    }
}
