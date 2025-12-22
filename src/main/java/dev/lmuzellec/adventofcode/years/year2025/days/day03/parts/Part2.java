package dev.lmuzellec.adventofcode.years.year2025.days.day03.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day03.Bank;
import dev.lmuzellec.adventofcode.years.year2025.days.day03.Day03;

import java.util.ArrayList;
import java.util.List;

@Part(2)
public class Part2 implements Day03<Long> {
    @Override
    public Long solve(List<Bank> input) {
        var joltagesSum = 0L;

        for (Bank bank : input) {
            joltagesSum += largestJoltage(bank);
        }

        return joltagesSum;
    }

    private Long largestJoltage(Bank bank) {
        var bankSize = bank.joltages().size();
        List<Long> joltages = new ArrayList<>(bank.joltages().subList(bankSize - 12, bankSize).stream().toList());

        for (int index = bankSize - 13; index >= 0; index--) {
            Long joltage = bank.joltages().get(index).longValue();

            if (joltage >= joltages.getFirst()) {
                var newJoltages = new ArrayList<>(joltages);
                newJoltages.set(0, joltage);
                for (int i = 1; i < joltages.size(); i++) {
                    if (joltages.get(i - 1) >= joltages.get(i)) {
                        newJoltages.set(i, joltages.get(i - 1));
                    } else {
                        break;
                    }
                }
                joltages = newJoltages;
            }
        }

        return joltages
                .stream()
                .reduce(0L, (result, element) -> result * 10 + element);
    }
}
