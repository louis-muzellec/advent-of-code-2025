package dev.lmuzellec.adventofcode.years.year2025.days.day03.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day03.Bank;
import dev.lmuzellec.adventofcode.years.year2025.days.day03.Day03;

import java.util.List;

@Part(1)
public class Part1 implements Day03<Long> {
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
        var first = bank.joltages().get(bankSize - 2);
        var second = bank.joltages().get(bankSize - 1);

        for (int index = bankSize - 3; index >= 0; index--) {
            var joltage = bank.joltages().get(index);
            if (joltage >= first) {
                if (first >= second) {
                    second = first;
                }
                first = joltage;
            }
        }

        return first * 10L + second;
    }
}
