package org.jmitchell238.aoc.aoc2026.day03;

import java.util.List;

public class Grid {
    // cells[row][column]
    private final Terrain[][] cells;

    private Grid(Terrain[][] cells) {
        this.cells = cells;
    }

    static Grid from(List<String> lines) {
        int width = lines.getFirst().length();   // columns = length of one line
        int height = lines.size();               // rows = number of lines

        Terrain[][] cells = new Terrain[height][width];   // [rows][columns]

        for (int row = 0; row < height; row++) {
            String line = lines.get(row);
            for (int column = 0; column < width; column++) {
                cells[row][column] = Terrain.fromChar(line.charAt(column));
            }
        }

        return new Grid(cells);
    }

    int rows() {
        return cells.length;
    }

    int columns() {
        return cells[0].length;
    }

    boolean inBounds(Position position) {
        return position.row() >= 0 && position.row() < rows()
                && position.column() >= 0 && position.column() < columns();
    }

    // anything off the map just counts as "not a tree"
    boolean isTree(Position position) {
        return inBounds(position) && cells[position.row()][position.column()] == Terrain.TREE;
    }
}