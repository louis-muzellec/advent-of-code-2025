package dev.lmuzellec.adventofcode.years.year2025.days.day09.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day09.Day09;
import dev.lmuzellec.adventofcode.years.year2025.days.day09.Tile;

import java.util.List;

@Part(1)
public class Part1 implements Day09 {
    @Override
    public Long solve(List<String> input) {
        var tiles = input.stream().map(Tile::new).toList();

        var maxArea = 0L;
        var maxTile1 = tiles.getFirst();
        var maxTile2 = tiles.get(1);

        for (int i = 0; i < tiles.size() - 1; i++) {
            for (int j = i + 1; j < tiles.size(); j++) {
                var area = tiles.get(i).area(tiles.get(j));
                if (area > maxArea) {
                    maxArea = area;
                    maxTile1 = tiles.get(i);
                    maxTile2 = tiles.get(j);
                }
            }
        }

        System.out.println(maxTile1);
        System.out.println(maxTile2);

        return maxArea;
    }
}
