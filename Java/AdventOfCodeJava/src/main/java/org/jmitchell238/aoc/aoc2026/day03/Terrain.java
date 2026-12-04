package org.jmitchell238.aoc.aoc2026.day03;

enum Terrain {
    TREE, GROUND;

    // '#' -> TREE, '.' -> GROUND
    static Terrain fromChar(char character) {
        if (character == '#') {
            return TREE;
        }

        if (character == '.') {
            return GROUND;
        }

        // anything else means bad input, so blow up instead of guessing
        throw new IllegalArgumentException("Character isn't # or . : '" + character + "'");
    }
}
