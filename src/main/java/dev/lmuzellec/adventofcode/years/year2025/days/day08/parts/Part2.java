package dev.lmuzellec.adventofcode.years.year2025.days.day08.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day08.Day08;
import dev.lmuzellec.adventofcode.years.year2025.days.day08.Edge;
import dev.lmuzellec.adventofcode.years.year2025.days.day08.Position3D;

import java.util.*;

@Part(2)
public class Part2 implements Day08<Long> {
    @Override
    public Long solve(List<String> input) {
        var size = input.size();
        var positions = input.stream().map(Position3D::new).toList();

        var edges = new ArrayList<Edge>();
        var connected = new HashMap<Position3D, Set<Position3D>>(size);

        for (int i = 0; i < size; i++) {
            var positionA = positions.get(i);
            connected.put(positionA, new HashSet<>(size));
            connected.get(positionA).add(positionA);

            for (int j = i + 1; j < size; j++) {
                var positionB = positions.get(j);

                edges.add(new Edge(positionA, positionB, positionA.straightLineDistanceSquared(positionB)));
            }
        }

        edges.sort(Comparator.comparing(Edge::straightLineDistanceSquared));

        var index = 0;

        while (true) {
            var current = edges.get(index);

            if (connected.get(current.a()).contains(current.b())) {
                index++;
                continue;
            }

            var combinedCircuit = new HashSet<>(connected.get(current.a()));
            combinedCircuit.addAll(connected.get(current.b()));

            if (combinedCircuit.size() == size) {
                break;
            }

            for (var partOfCircuit : combinedCircuit) {
                connected.get(partOfCircuit).addAll(combinedCircuit);
            }

            index++;
        }

        var lastConnectingEdge = edges.get(index);

        return (long) (lastConnectingEdge.a().x() * lastConnectingEdge.b().x());
    }
}
