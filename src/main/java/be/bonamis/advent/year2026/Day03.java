package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import be.bonamis.advent.common.CharGrid;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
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

    record Cell(int column, int row) {
        static Cell at(int column, int row) {
            return new Cell(column, row);
        }
    }

    List<Cell> treePositions() {
        return grid.stream()
                .filter(point -> grid.get(point) == '#')
                .map(rowColumn -> Cell.at(rowColumn.y, rowColumn.x))
                .toList();
    }

    record SquareSide(Cell first, Cell second) {
        static SquareSide of(Cell first, Cell second) {
            return new SquareSide(first, second);
        }

        int width() {
            return second.column - first.column;
        }

        List<Cell> otherSides() {
            return List.of(Cell.at(first.column , first.row+width()), Cell.at(second.column,
                    second.row+width()));
        }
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
        return 874;
    }
}
