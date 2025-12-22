package dev.lmuzellec;

import dev.lmuzellec.adventofcode.input.ScannerInputRetriever;
import dev.lmuzellec.adventofcode.years.year2025.days.day11.parts.Part1;

public class Main {
    static void main() {
        var inputRetriever = new ScannerInputRetriever();

        var solver = new Part1();

        var input = inputRetriever.retrieveInput();

        long startTime = System.nanoTime();
        var result = solver.solve(input.toList());
        long endTime = System.nanoTime();
        long duration = (endTime - startTime) / 1000000;

        System.out.printf("Result: %d\n", result);
        System.out.printf("Duration: %dms\n", duration);
    }
}
