package dev.lmuzellec.adventofcode.years.year2025.days.day06.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day06.Day06;
import dev.lmuzellec.adventofcode.years.year2025.days.day06.OperationFactory;
import dev.lmuzellec.adventofcode.years.year2025.days.day06.Problem;

import java.util.Arrays;
import java.util.List;

@Part(1)
public class Part1 implements Day06<Long> {
    @Override
    public Long solve(List<String> input) {
        var operations = Arrays.stream(input.getLast().split(" +"))
                .map(OperationFactory::create);

        var problems = operations
                .map(Problem::new)
                .toList();

        for (var numbers : input.subList(0, input.size() - 1)) {
            var stringNumbers = numbers.split(" +");
            for (int x = 0; x < stringNumbers.length; x++) {
                var number = Long.parseLong(stringNumbers[x]);
                problems.get(x).addNumber(number);
            }
        }

        return problems
                .stream()
                .map(Problem::solve)
                .reduce(0L, Long::sum);
    }
}
