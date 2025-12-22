package dev.lmuzellec.adventofcode.years.year2025.days.day11.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day11.Day11;

import java.util.*;

@Part(1)
public class Part1 implements Day11 {
    @Override
    public Long solve(List<String> input) {
        Map<String, List<String>> successors = new HashMap<>();
        Map<String, List<String>> predecessors = new HashMap<>();
        predecessors.put("out", new ArrayList<>());

        for (String line : input) {
            var node = line.substring(0, 3);
            var nodeSuccessors = new ArrayList<String>();
            predecessors.put(node, new ArrayList<>());
            for (int i = 5; i + 3 <= line.length(); i += 4) {
                var successor = line.substring(i, i + 3);
                nodeSuccessors.add(successor);
            }
            successors.put(node, nodeSuccessors);
        }

        for (Map.Entry<String, List<String>> entry : successors.entrySet()) {
            String node = entry.getKey();
            List<String> nodeSuccessors = entry.getValue();
            for (var successor : nodeSuccessors) {
                predecessors.get(successor).add(node);
            }
        }

        return (long) reversePath("out", predecessors);
    }

    private Integer reversePath(String node, Map<String, List<String>> successors) {
        Deque<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        queue.add(node);

        var counter = 0;
        while (!queue.isEmpty()) {
            var current = queue.pop();

            if (visited.contains(current)) {
                continue;
            }
            visited.add(current);
            counter++;

            for (var successor : successors.get(current)) {
                queue.add(successor);
            }

        }
        return counter;
    }
}
