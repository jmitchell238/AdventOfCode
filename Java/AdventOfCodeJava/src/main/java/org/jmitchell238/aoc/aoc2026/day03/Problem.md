**--- Day 3: Foggy Forest ---**

## Part 1

### Summary

Your puzzle input is a map of a forest: a grid where `#` is a tree and `.` is
ground. Count how many times four trees sit exactly on the four corners of a
grid-aligned square (sides parallel to the rows and columns). Squares of any
size count, including the smallest 2x2 one, and squares may overlap or share
trees.

- A 5x5 map with trees only in its four corners has **1** square.
- The `#.#.#` / `.....` map below has **5** (four small and one large).
- A 5x5 map that is all `#` has **30**.

### Full text

The train comes to a stop in a large, misty forest. The Elves are here for
petrichor, and they need the highest quality petrichor possible. The best
petrichor comes from natural forests, but the Elves are having trouble
remembering whether this part of the forest is natural or artificial.

The local afforestation protocols call for trees in artificial forests to be
somewhat evenly spaced, causing them to sometimes appear in predictable
arrangements. Even if the forest has been left unattended for a while, these
predictable arrangements can sometimes still be detected.

That's where you come in. The Elves hand you a map of all of the trees in the
area (your puzzle input).

The map is a grid where each position either contains a tree (`#`) or just
ground (`.`). Your job is to count the number of times that four trees occur
exactly at the four corners of a grid-aligned square.

For example, each of these small maps contains one square:

```
#...#
.....
.....
.....
#...#
```

```
.#..#
.....
.....
.#..#
.....
```

```
.....
.....
.##..
.##..
.....
```

```
#.###
.##.#
##.##
.#.#.
.##.#
```

These maps each contain two squares:

```
#..#
.##.
.##.
#..#
```

```
#...#
.....
..#.#
.....
#.#.#
```

```
#...#..
.......
..#...#
.......
#...#..
.......
..#...#
```

```
.##..
.##.#
.....
#.##.
..##.
```

This map contains 5 squares (four small and one large):

```
#.#.#
.....
#.#.#
.....
#.#.#
```

This map contains 30 squares:

```
#####
#####
#####
#####
#####
```

Analyze your map of all the trees in the area. How many squares does the map
contain?

---

## Part 2

### Summary

Same map, but now squares can be **rotated** at any angle: four trees count as
a square whenever they sit on the four corners of a true square (equal sides,
right angles), even if its sides aren't parallel to the rows and columns. Count
all of them, including the grid-aligned ones from Part 1.

- A tilted square like `(0,1) (1,4) (4,3) (3,0)` counts.
- The busy `#.###` map from Part 1 had **1** square; with rotations it has **5**.
- A 7x7 map of all `#` has **196**.

Your Part 1 answer was **347**.

### Full text

As you're finishing your analysis, one of the Elves points out that the local
afforestation protocols don't actually require that the trees be planted in a
grid-aligned way. The resulting squares might be rotated!

Your job is once again to count squares, but now, you'll need to include
squares at any rotation. For example, these maps each contain one square:

```
#...#
.....
.....
.....
#...#
```

```
.#...
....#
.....
#....
...#.
```

```
..#..
.....
#...#
.....
..#..
```

```
....#..
.......
#......
.......
......#
.......
..#....
```

These maps each contain 6 squares (four small squares, a medium square, and a
large square):

```
#..#..#
.......
.......
#..#..#
.......
.......
#..#..#
```

```
..#....
....#..
.#....#
...#...
#....#.
..#....
....#..
```

This map contains 5 squares:

```
#.###
.##.#
##.##
.#.#.
.##.#
```

This map contains 196 squares:

```
#######
#######
#######
#######
#######
#######
#######
```

Analyze your map again. Allowing for rotated squares, how many squares does the
map contain?
