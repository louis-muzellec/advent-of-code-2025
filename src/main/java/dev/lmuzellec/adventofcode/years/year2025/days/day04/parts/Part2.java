package dev.lmuzellec.adventofcode.years.year2025.days.day04.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day04.Day04;
import dev.lmuzellec.adventofcode.years.year2025.days.day04.Grid;
import dev.lmuzellec.adventofcode.years.year2025.days.day04.RollOfPaper;

import java.util.ArrayList;
import java.util.List;

@Part(2)
public class Part2 implements Day04<Long> {
    @Override
    public Long solve(Grid input) {
        var result = 0L;
        var grid = input.grid();
        var nGrid = new ArrayList<List<RollOfPaper>>();

        grid.forEach(row -> {
            nGrid.add(new ArrayList<>(row.stream().map(b -> new RollOfPaper()).toList()));
        });

        for (int y = 0; y < grid.size(); y++) {
            for (int x = 0; x < grid.get(y).size(); x++) {
                var rollOfPaper = nGrid.get(y).get(x);
                if (!grid.get(y).get(x)) {
                    rollOfPaper.delete();
                    continue;
                }

                if (y - 1 >= 0) {
                    if (x - 1 >= 0)
                        nGrid.get(y - 1).get(x - 1).add(rollOfPaper);
                    nGrid.get(y - 1).get(x).add(rollOfPaper);
                    if (x + 1 < grid.get(y).size())
                        nGrid.get(y - 1).get(x + 1).add(rollOfPaper);
                }
                if (x - 1 >= 0)
                    nGrid.get(y).get(x - 1).add(rollOfPaper);
                if (x + 1 < grid.get(y).size())
                    nGrid.get(y).get(x + 1).add(rollOfPaper);
                if (y + 1 < grid.size()) {
                    if (x - 1 >= 0)
                        nGrid.get(y + 1).get(x - 1).add(rollOfPaper);
                    nGrid.get(y + 1).get(x).add(rollOfPaper);
                    if (x + 1 < grid.get(y).size())
                        nGrid.get(y + 1).get(x + 1).add(rollOfPaper);
                }
            }
        }

        boolean changed;
        do {
            changed = false;
            for (var rollOfPapers : nGrid) {
                for (var rollOfPaper : rollOfPapers) {
                    if (!rollOfPaper.isActive()) {
                        continue;
                    }

                    if (rollOfPaper.size() < 4) {
                        result++;
                        rollOfPaper.delete();
                        changed = true;
                    }
                }
            }
        } while (changed);

        return result;
    }
}
