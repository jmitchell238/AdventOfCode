package org.jmitchell238.aoc.aoc2026.day03;

record Position(int row, int column) {
    // move from this spot: rowsDown down, columnsRight right (negative goes up / left)
    Position plus(int rowsDown, int columnsRight) {
        int newRow = row + rowsDown;
        int newColumn = column + columnsRight;
        return new Position(newRow, newColumn);
    }
}