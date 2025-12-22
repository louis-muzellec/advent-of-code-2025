package dev.lmuzellec.adventofcode.years.year2025.days.day06.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day06.Day06;
import dev.lmuzellec.adventofcode.years.year2025.days.day06.OperationFactory;
import dev.lmuzellec.adventofcode.years.year2025.days.day06.Problem;

import java.util.Arrays;
import java.util.List;

@Part(2)
public class Part2 implements Day06<Long> {
    @Override
    public Long solve(List<String> input) {
        var operations = Arrays.stream(input.getLast().split(" +"))
                .map(OperationFactory::create);

        var problems = operations
                .map(Problem::new)
                .toList();

        var inputWidth = input.getFirst().length();

        var currentProblemIndex = problems.size() - 1;
        for (int index = inputWidth - 1; index >= 0; index--) {
            var currentNum = new StringBuilder();
            for (int i = 0; i < input.size() - 1; i++) {
                currentNum.append(input.get(i).charAt(index));
            }
            try {
                problems.get(currentProblemIndex).addNumber(Long.parseLong(currentNum.toString().trim()));
            } catch (NumberFormatException e) {
                currentProblemIndex--;
            }
        }

        return problems
                .stream()
                .map(Problem::solve)
                .reduce(0L, Long::sum);
    }
}
