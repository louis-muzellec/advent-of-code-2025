package dev.lmuzellec.adventofcode.years.year2025.days.day04.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day04.Day04;
import dev.lmuzellec.adventofcode.years.year2025.days.day04.Grid;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Part(1)
public class Part1 implements Day04<Long> {
    @Override
    public Long solve(Grid input) {
        var result = 0L;
        var grid = input.grid();
        var nGrid = new ArrayList<List<AtomicInteger>>();

        grid.forEach(row -> {
            nGrid.add(new ArrayList<>(row.stream().map(b -> new AtomicInteger()).toList()));
        });

        for (int y = 0; y < grid.size(); y++) {
            for (int x = 0; x < grid.get(y).size(); x++) {
                if (!grid.get(y).get(x)) {
                    continue;
                }
                if (y - 1 >= 0) {
                    if (x - 1 >= 0)
                        nGrid.get(y - 1).get(x - 1).incrementAndGet();
                    nGrid.get(y - 1).get(x).incrementAndGet();
                    if (x + 1 < grid.get(y).size())
                        nGrid.get(y - 1).get(x + 1).incrementAndGet();
                }
                if (x - 1 >= 0)
                    nGrid.get(y).get(x - 1).incrementAndGet();
                if (x + 1 < grid.get(y).size())
                    nGrid.get(y).get(x + 1).incrementAndGet();
                if (y + 1 < grid.size()) {
                    if (x - 1 >= 0)
                        nGrid.get(y + 1).get(x - 1).incrementAndGet();
                    nGrid.get(y + 1).get(x).incrementAndGet();
                    if (x + 1 < grid.get(y).size())
                        nGrid.get(y + 1).get(x + 1).incrementAndGet();
                }
            }
        }

        for (int y = 0; y < grid.size(); y++) {
            for (int x = 0; x < grid.get(y).size(); x++) {
                if (!grid.get(y).get(x)) {
                    continue;
                }

                if (nGrid.get(y).get(x).get() < 4) {
                    result++;
                }
            }
        }

        return result;
    }
}
