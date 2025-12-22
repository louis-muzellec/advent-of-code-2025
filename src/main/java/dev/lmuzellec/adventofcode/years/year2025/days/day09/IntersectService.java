package dev.lmuzellec.adventofcode.years.year2025.days.day09;

import java.util.Objects;

public class IntersectService {
    public static boolean rectangleIntersect(Tile tile1, Tile tile2, Tile otherTile1, Tile otherTile2) {
        var crossTile1 = new Tile(tile1.x(), tile2.y());
        var crossTile2 = new Tile(tile2.x(), tile1.y());

        return inside(tile1, tile2, otherTile1, otherTile2) ||
                traverse(tile1, tile2, otherTile1, otherTile2) ||
                segmentIntersect(tile1, crossTile1, otherTile1, otherTile2) ||
                segmentIntersect(crossTile1, tile2, otherTile1, otherTile2) ||
                segmentIntersect(tile1, crossTile2, otherTile1, otherTile2) ||
                segmentIntersect(crossTile2, tile2, otherTile1, otherTile2);
    }

    private static boolean inside(Tile tile1, Tile tile2, Tile otherTile1, Tile otherTile2) {
        var minTileX = Math.min(tile1.x(), tile2.x());
        var maxTileX = Math.max(tile1.x(), tile2.x());
        var minTileY = Math.min(tile1.y(), tile2.y());
        var maxTileY = Math.max(tile1.y(), tile2.y());

        return minTileX < otherTile1.x() && otherTile1.x() < maxTileX &&
                minTileX < otherTile2.x() && otherTile2.x() < maxTileX &&
                minTileY < otherTile1.y() && otherTile1.y() < maxTileY &&
                minTileY < otherTile2.y() && otherTile2.y() < maxTileY;
    }

    private static boolean traverse(Tile tile1, Tile tile2, Tile otherTile1, Tile otherTile2) {
        var minTileX = Math.min(tile1.x(), tile2.x());
        var maxTileX = Math.max(tile1.x(), tile2.x());
        var minTileY = Math.min(tile1.y(), tile2.y());
        var maxTileY = Math.max(tile1.y(), tile2.y());

        if (Objects.equals(otherTile1.x(), otherTile2.x())) {
            long otherTilerX = otherTile1.x();
            return minTileX < otherTilerX && otherTilerX < maxTileX &&
                    minTileY < otherTile1.y() && otherTile1.y() < maxTileY &&
                    minTileY < otherTile2.y() && otherTile2.y() < maxTileY;
        } else {
            long otherTilerY = otherTile1.y();
            return minTileY < otherTilerY && otherTilerY < maxTileY &&
                    minTileX < otherTile1.x() && otherTile1.x() < maxTileX &&
                    minTileX < otherTile2.x() && otherTile2.x() < maxTileX;
        }
    }

    public static boolean segmentIntersect(Tile tile1, Tile tile2, Tile otherTile1, Tile otherTile2) {
        var minTileX = Math.min(tile1.x(), tile2.x());
        var maxTileX = Math.max(tile1.x(), tile2.x());
        var minTileY = Math.min(tile1.y(), tile2.y());
        var maxTileY = Math.max(tile1.y(), tile2.y());

        var otherMinTileX = Math.min(otherTile1.x(), otherTile2.x());
        var otherMaxTileX = Math.max(otherTile1.x(), otherTile2.x());
        var otherMinTileY = Math.min(otherTile1.y(), otherTile2.y());
        var otherMaxTileY = Math.max(otherTile1.y(), otherTile2.y());

        if (Objects.equals(tile1.x(), tile2.x())) {
            long tileX = tile1.x();
            if (otherMinTileX < tileX && tileX < otherMaxTileX) {
                long otherTileY = otherTile1.y();
                return minTileY < otherTileY && otherTileY < maxTileY;
            } else {
                return false;
            }
        } else {
            long tileY = tile1.y();
            if (otherMinTileY < tileY && tileY < otherMaxTileY) {
                long otherTileX = otherTile1.x();
                return minTileX < otherTileX && otherTileX < maxTileX;
            } else {
                return false;
            }
        }
    }
}
