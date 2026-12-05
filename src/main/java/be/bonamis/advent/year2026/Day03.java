package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import be.bonamis.advent.common.CharGrid;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Slf4j
@Getter
public class Day03 extends TextDaySolver {

    private final CharGrid grid;

    public Day03(List<String> puzzle) {
        super(puzzle);
        this.grid = new CharGrid(this.puzzle.stream().map(String::toCharArray).toArray(char[][]::new));
    }

    public Day03(InputStream inputStream) {
        super(inputStream);
        this.grid = new CharGrid(this.puzzle.stream().map(String::toCharArray).toArray(char[][]::new));
    }

    List<Cell> treePositions() {
        return grid.stream()
                .filter(point -> grid.get(point) == '#')
                .map(rowColumn -> Cell.at(rowColumn.y, rowColumn.x))
                .toList();
    }

    record Cell(int column, int row) {
        static Cell at(int column, int row) {
            return new Cell(column, row);
        }
    }

    record SquareSide(Cell first, Cell second) {
        static SquareSide of(Cell first, Cell second) {
            return new SquareSide(first, second);
        }

        int width() {
            return second.column - first.column;
        }

        List<Cell> otherSides() {
            return List.of(Cell.at(first.column, first.row + width()), Cell.at(second.column,
                    second.row + width()));
        }

        record LozengeDimensions(int width, int height) {
            static LozengeDimensions of(int width, int height) {
                return new LozengeDimensions(width, height);
            }
        }

        LozengeDimensions lozengeDimensions() {
            return LozengeDimensions.of(this.second.column - this.first.column,
                    this.second.row - this.first.row);
        }

        /*
        LozengeDimensions rotated(){
                return new LozengeDimensions(height, -width);
            }
         */

        List<Cell> otherLozengeSides() {
            /*
            new LozengeDimensions(height, -width)
             */
            var rotatedWidth = lozengeDimensions().height();
            var rotatedHeight = -lozengeDimensions().width();
            log.debug("rotatedWidth={}, rotatedHeight={}", rotatedWidth, rotatedHeight);
            log.debug("first: {}", first);
            var rotatedFirst = Cell.at(first.column - rotatedWidth, first.row - rotatedHeight);
            log.debug("rotatedFirst: {}", rotatedFirst);
            var rotatedSecond = Cell.at(second.column - rotatedWidth, second.row - rotatedHeight);
            log.debug("rotatedSecond: {}", rotatedSecond);
            log.debug("second: {}", second);
            return List.of(rotatedFirst, rotatedSecond);
        }

        /*
        15:05:34.892 [main] DEBUG be.bonamis.advent.year2026.Day03 - [Cell[column=1, row=0],
        Cell[column=4, row=1], Cell[column=0, row=3], Cell[column=3, row=4]]

         */
    }

    @Override
    public long solvePart01() {
        List<Cell> trees = treePositions();
        log.debug("{}", trees);
        //Cell cell1 = trees.get(0);
        var sides = trees
                .stream()
                .flatMap(cell -> trees.stream().map(cell2 -> SquareSide.of(cell, cell2)))
                .filter(side -> isAtTheRightSide(side.first, side.second));
        //sides.forEach(cell -> log.info("side; {}, others: {}", cell, cell.otherSides()));
        var brol = sides.filter(side -> {
            List<Cell> otherSides = side.otherSides();
            return trees.contains(otherSides.get(0)) && trees.contains(otherSides.get(1));
        });

        return brol.count();
    }

    private boolean isAtTheRightSide(Cell cell, Cell cell2) {
        return (cell2.column > cell.column) && (cell2.row == cell.row);
    }

    @Override
    public long solvePart02() {
        List<Cell> trees = treePositions();
        for (Cell tree : trees) {
            log.debug("{}", tree);
        }
        //Cell cell = trees.get(0);

        var brol = trees.stream().flatMap(cell -> {
            log.debug("cell 1{}", cell);
            var otherSides = new ArrayList<>(trees);
            otherSides.remove(cell);
            //Cell attempt = otherSides.get(0);

            return otherSides.stream().map(attempt -> SquareSide.of(cell, attempt));

            /*log.debug("another cell {}", attempt);
            var squareSide = SquareSide.of(cell, attempt);
            var dim = squareSide.lozengeDimensions();
            log.debug("dim {}", dim);
            log.debug("squareSide otherLozengeSides {}", squareSide.otherLozengeSides());
            return null;*/
        });

        long count = brol.filter(squareSide -> {
            //var squareSide = SquareSide.of(cell, attempt);
            var dim = squareSide.lozengeDimensions();
            log.debug("dim {}", dim);
            List<Cell> otherSides = squareSide.otherLozengeSides();
            log.debug("squareSide otherLozengeSides {}", otherSides);
            return trees.contains(otherSides.get(0)) && trees.contains(otherSides.get(1));
        }).count();
        log.debug("count {}", count);

        return count / 4;
    }
}
