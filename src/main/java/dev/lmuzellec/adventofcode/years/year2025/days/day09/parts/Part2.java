package dev.lmuzellec.adventofcode.years.year2025.days.day09.parts;

import dev.lmuzellec.adventofcode.annotation.Part;
import dev.lmuzellec.adventofcode.years.year2025.days.day09.Day09;
import dev.lmuzellec.adventofcode.years.year2025.days.day09.Tile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import static dev.lmuzellec.adventofcode.years.year2025.days.day09.IntersectService.rectangleIntersect;

@Part(2)
public class Part2 implements Day09 {
    @Override
    public Long solve(List<String> input) {
        var tiles = input.stream().map(Tile::new).toList();

        var maxArea = 0L;
        var maxTile1 = tiles.getFirst();
        var maxTile2 = tiles.get(1);

        for (int i = 0; i < tiles.size() - 1; i++) {
            var tile1 = tiles.get(i);
            for (int j = i + 1; j < tiles.size(); j++) {
                var tile2 = tiles.get(j);
                var area = tile1.area(tile2);
                if (area <= maxArea) {
                    continue;
                }

                var segmentIntersect = false;
                for (int x = 0; x < tiles.size() - 1; x++) {
                    var otherTile1 = tiles.get(x);
                    var otherTile2 = tiles.get(x + 1);

                    if (rectangleIntersect(tile1, tile2, otherTile1, otherTile2)) {
                        segmentIntersect = true;
                        break;
                    }
                }
                if (!segmentIntersect) {
                    maxArea = area;
                    maxTile1 = tile1;
                    maxTile2 = tile2;
                }
            }
        }

        System.out.println(maxTile1);
        System.out.println(maxTile2);

        generateImage(tiles, maxTile1, maxTile2);

        return maxArea;
    }

    private void generateImage(final List<Tile> tiles, Tile maxTile1, Tile maxTile2) {
        var bufferedImage = new BufferedImage(1_000, 1_000, BufferedImage.TYPE_INT_RGB);
        var graphics = bufferedImage.getGraphics();
        graphics.setColor(Color.WHITE);
        graphics.fillRect(0, 0, 1_000, 1_000);
        graphics.setColor(Color.BLUE);

        for (int i = 0; i < tiles.size() - 1; i++) {
            var progress = ((double) i) / ((double) tiles.size());
            var r = Math.max(0, 255.0 * (1.0 - 2 * progress));
            var g = 255.0 * 2 * (0.5 - Math.abs(progress - 0.5));
            var b = Math.max(0, 255.0 * (2 * progress - 1));
            graphics.setColor(new Color((int) r, (int) g, (int) b));
            var tile1 = tiles.get(i);
            var tile2 = tiles.get(i + 1);

            graphics.drawLine(tile1.x().intValue() / 100, tile1.y().intValue() / 100, tile2.x().intValue() / 100, tile2.y().intValue() / 100);
        }
        graphics.drawLine(
                tiles.getLast().x().intValue() / 100,
                tiles.getLast().y().intValue() / 100,
                tiles.getFirst().x().intValue() / 100,
                tiles.getFirst().y().intValue() / 100
        );

        graphics.setColor(Color.BLACK);

        graphics.drawRect(14147 / 100, 16842 / 100, (84879 - 14147) / 100, (84065 - 16842) / 100);
        graphics.drawLine(14147 / 100, 16842 / 100, 84879 / 100, 84065 / 100);

        var minTileX = (int) Math.min(maxTile1.x(), maxTile2.x());
        var maxTileX = (int) Math.max(maxTile1.x(), maxTile2.x());
        var minTileY = (int) Math.min(maxTile1.y(), maxTile2.y());
        var maxTileY = (int) Math.max(maxTile1.y(), maxTile2.y());

        graphics.setColor(Color.PINK);

        graphics.drawRect(minTileX / 100, minTileY / 100, (maxTileX - minTileX) / 100, (maxTileY - minTileY) / 100);
        graphics.drawLine(minTileX / 100, minTileY / 100, maxTileX / 100, maxTileY / 100);

        var outputfile = new File("saved.png");
        try {
            ImageIO.write(bufferedImage, "png", outputfile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
