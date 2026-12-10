package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import be.bonamis.advent.common.CharGrid;
import lombok.Getter;
import org.jgrapht.alg.shortestpath.BFSShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

import java.awt.Point;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toUnmodifiableSet;

@Getter
public class Day10 extends TextDaySolver {

    private final Input input;

    public Day10(InputStream inputStream) {
        super(inputStream);
        this.input = Input.of(this.puzzle);
    }

    public Day10(String input) {
        super(input.lines().toList());
        this.input = Input.of(this.puzzle);
    }

    record Input(List<Region> regions) {
        static Input of(List<String> lines) {
            return new Input(Range.split(lines.size(), index -> lines.get(index).isBlank())
                    .map(range -> Region.parse(lines.subList(range.startInclusive(), range.endExclusive())))
                    .toList());
        }
    }

    record Region(List<Tile> tiles, List<Area> areas) {
        long minimumInstructions() {
            return areas.stream().mapToLong(Area::minimumInstructions).sum();
        }

        private static Region parse(List<String> lines) {
            CharGrid grid = CharGrid.of(lines);
            List<String> columns = grid.rowsAsLines2();
            List<Tile> tiles = grid.stream()
                    .map(point -> Tile.parse(Cell.at(point), grid.get(point)))
                    .toList();
            List<Area> areas = Range.split(columns.size(),
                            index -> columns.get(index).chars().allMatch(symbol -> symbol == '#'))
                    .map(range -> Area.from(range, tiles))
                    .toList();
            return new Region(tiles, areas);
        }
    }

    record Tile(Cell cell, Terrain terrain, boolean robotStart) {
        private static Tile parse(Cell cell, char symbol) {
            Terrain terrain = switch (symbol) {
                case '.', '@' -> Terrain.PATH;
                case '#' -> Terrain.CRYSTAL;
                case 'S' -> Terrain.SHELTER;
                default -> throw new IllegalArgumentException("Invalid terrain at " + cell + ": " + symbol);
            };
            return new Tile(cell, terrain, symbol == '@');
        }
    }

    record Area(List<Tile> walkableTiles) {
        long minimumInstructions() {
            Set<Cell> starts = robotStarts();
            if (starts.isEmpty()) {
                return 0;
            }
            if (starts.size() > 1) {
                throw new IllegalStateException("Expected one robot per area, found " + starts.size());
            }

            var graph = new SimpleGraph<Cell, DefaultEdge>(DefaultEdge.class);
            Set<Cell> cells = walkableCells();
            cells.forEach(graph::addVertex);
            cells.forEach(cell -> Stream.of(
                            Cell.at(cell.column() + 1, cell.row()),
                            Cell.at(cell.column(), cell.row() + 1))
                    .filter(cells::contains)
                    .forEach(neighbor -> graph.addEdge(cell, neighbor)));

            Cell start = starts.iterator().next();
            var paths = new BFSShortestPath<>(graph).getPaths(start);
            return (long) shelters().stream()
                    .mapToDouble(paths::getWeight)
                    .filter(Double::isFinite)
                    .min()
                    .orElseThrow(() -> new IllegalStateException("No shelter reachable from " + start));
        }

        private static Area from(Range columns, List<Tile> tiles) {
            return new Area(tiles.stream()
                    .filter(tile -> columns.contains(tile.cell().column()) && tile.terrain() != Terrain.CRYSTAL)
                    .toList());
        }

        Set<Cell> walkableCells() {
            return walkableTiles.stream().map(Tile::cell).collect(toUnmodifiableSet());
        }

        Set<Cell> robotStarts() {
            return walkableTiles.stream()
                    .filter(Tile::robotStart)
                    .map(Tile::cell)
                    .collect(toUnmodifiableSet());
        }

        Set<Cell> shelters() {
            return walkableTiles.stream()
                    .filter(tile -> tile.terrain() == Terrain.SHELTER)
                    .map(Tile::cell)
                    .collect(toUnmodifiableSet());
        }
    }

    private record Range(int startInclusive, int endExclusive) {
        static Stream<Range> split(int size, IntPredicate isSeparator) {
            int[] boundaries = IntStream.concat(IntStream.of(-1),
                    IntStream.rangeClosed(0, size).filter(index -> index == size || isSeparator.test(index)))
                    .toArray();
            return IntStream.range(1, boundaries.length)
                    .mapToObj(index -> new Range(boundaries[index - 1] + 1, boundaries[index]))
                    .filter(range -> range.startInclusive() < range.endExclusive());
        }

        boolean contains(int index) {
            return index >= startInclusive && index < endExclusive;
        }
    }

    record Cell(int column, int row) {
        static Cell at(int column, int row) {
            return new Cell(column, row);
        }

        private static Cell at(Point point) {
            return at(point.x, point.y);
        }
    }

    enum Terrain {
        PATH, CRYSTAL, SHELTER
    }

    @Override
    public long solvePart01() {
        return input.regions().stream()
                .mapToLong(Region::minimumInstructions)
                .reduce(1L, (product, total) -> product * total);
    }

    @Override
    public long solvePart02() {
        return 0;
    }
}
