package dev.lmuzellec.adventofcode.years.year2025.days.day10.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day10.Day10;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Part(1)
public class Part1 implements Day10 {

    private final Pattern targetPattern = Pattern.compile("\\[(.*)]");
    private final Pattern actionPattern = Pattern.compile("\\(([\\d,]*)\\)");

    @Override
    public Long solve(List<String> input) {
        var sum = 0L;

        for (var line : input) {
            sum += minimumButtonPresses(line);
        }

        return sum;
    }

    private Integer minimumButtonPresses(String input) {
        var target = target(input);
        var actions = actions(input);
        var actionsSet = new HashSet<>(actions);

        if (target == 0) {
            return 0;
        }

        if (actionsSet.contains(target)) {
            return 1;
        }

        for (var action : actionsSet) {
            if (actionsSet.contains(target ^ action)) {
                return 2;
            }
        }

        return dfs(0, 0, actions, target);
    }

    private Integer dfs(Integer state, Integer index, List<Integer> actions, Integer target) {
        if (Objects.equals(state, target)) {
            return 0;
        }

        if (index >= actions.size()) {
            return 1_000;
        }

        var withoutAction = dfs(state, index + 1, actions, target);
        var withAction = 1 + dfs(state ^ actions.get(index), index + 1, actions, target);

        return Math.min(withoutAction, withAction);
    }

    private Integer target(String input) {
        Matcher matcher = targetPattern.matcher(input);
        if (!matcher.find()) {
            throw new IllegalArgumentException();
        }
        var target = 0;
        for (var c : new StringBuilder(matcher.group(1)).reverse().toString().toCharArray()) {
            target <<= 1;
            target |= c == '#' ? 1 : 0;
        }
        return target;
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
