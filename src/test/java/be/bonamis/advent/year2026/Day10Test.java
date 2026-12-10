package be.bonamis.advent.year2026;

import be.bonamis.advent.year2026.Day10.Cell;
import be.bonamis.advent.year2026.Day10.Terrain;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class Day10Test {

    private static final List<String> SAMPLE = List.of(
                "###################",
                "#@#...#@....#@....#",
                "#.#.#.#.###.#.#####",
                "#...#.#.#.#.#.#...#",
                "#.#####.#.#.#.#.#.#",
                "#....S#...#S#...#S#",
                "###################",
                "",
                "#########################",
                "#@..#.#@....#@..#.#@....#",
                "#.###.#.#####.#.#.#####.#",
                "#.....#.#...#.#.#.#.#...#",
                "#####.#.#.###.###.#.#.###",
                "#....S#....S#....S#....S#",
                "#########################",
                "",
                "#########################",
                "#@..#...#@....#.#@......#",
                "#.#.#.#.#.#####.#.#.#####",
                "#.#...#.#.#.....#.#.....#",
                "#.#######.#.###.#.#####.#",
                "#...#...#.#...#.#.#...#.#",
                "#.#.#.###.###.#.#.###.#.#",
                "#.#....S#.....#S#...#..S#",
                "#########################");

    @Test
    void parsesSampleRegionsAndAreas() {
        var input = Day10.Input.of(SAMPLE);
        assertThat(input.regions()).hasSize(3);
        assertThat(input.regions()).extracting(region -> region.areas().size())
                .containsExactly(3, 4, 3);
        var first = input.regions().get(0);
        assertTile(first, Cell.at(1, 1), Terrain.PATH, true);
        assertTile(first, Cell.at(0, 0), Terrain.CRYSTAL, false);
        assertTile(first, Cell.at(5, 5), Terrain.SHELTER, false);
        var area = first.areas().stream()
                .filter(candidate -> candidate.robotStarts().contains(Cell.at(1, 1)))
                .findFirst().orElseThrow();
        assertThat(area.robotStarts()).containsExactlyInAnyOrder(Cell.at(1, 1));
        assertThat(area.shelters()).containsExactlyInAnyOrder(Cell.at(5, 5));
        assertThat(area.walkableCells()).containsExactlyInAnyOrder(
                Cell.at(1, 1), Cell.at(3, 1), Cell.at(4, 1), Cell.at(5, 1),
                Cell.at(1, 2), Cell.at(3, 2), Cell.at(5, 2),
                Cell.at(1, 3), Cell.at(2, 3), Cell.at(3, 3), Cell.at(5, 3),
                Cell.at(1, 4), Cell.at(1, 5), Cell.at(2, 5),
                Cell.at(3, 5), Cell.at(4, 5), Cell.at(5, 5));
    }

    @Test
    void findsTheFirstRobotDistance() {
        var firstArea = Day10.Input.of(SAMPLE).regions().getFirst().areas().getFirst();
        assertThat(firstArea.minimumInstructions()).isEqualTo(8);
    }

    @Test
    void sumsTheRobotDistancesInEachRegion() {
        var regions = Day10.Input.of(SAMPLE).regions();
        assertThat(regions.getFirst().areas()).extracting(Day10.Area::minimumInstructions)
                .containsExactly(8L, 8L, 12L);
        assertThat(regions).extracting(Day10.Region::minimumInstructions)
                .containsExactly(28L, 36L, 48L);
    }

    @Test
    void multipliesTheRegionTotalsForPartOne() {
        assertThat(new Day10(String.join("\n", SAMPLE)).solvePart01()).isEqualTo(48_384);
    }

    @Test
    void splitsOnlyAtFullHeightCrystalColumns() {
        var input = Day10.Input.of(List.of("", "#@#S##@S#", "#.####..#", "##..#####", "", "", ".", ""));

        assertThat(input.regions()).hasSize(2);
        var first = input.regions().get(0);
        assertThat(first.areas()).satisfiesExactly(
                left -> {
                    assertThat(left.walkableCells()).containsExactlyInAnyOrder(
                            Cell.at(1, 0), Cell.at(3, 0), Cell.at(1, 1),
                            Cell.at(2, 2), Cell.at(3, 2));
                    assertThat(left.robotStarts()).containsExactly(Cell.at(1, 0));
                    assertThat(left.shelters()).containsExactly(Cell.at(3, 0));
                },
                right -> {
                    assertThat(right.walkableCells()).containsExactlyInAnyOrder(
                            Cell.at(6, 0), Cell.at(7, 0),
                            Cell.at(6, 1), Cell.at(7, 1));
                    assertThat(right.robotStarts()).containsExactly(Cell.at(6, 0));
                    assertThat(right.shelters()).containsExactly(Cell.at(7, 0));
                });
        assertThat(input.regions().get(1).areas()).singleElement().satisfies(area ->
                assertThat(area.walkableCells()).containsExactlyInAnyOrder(Cell.at(0, 0)));
    }

    private static void assertTile(Day10.Region region, Cell cell, Terrain terrain, boolean robotStart) {
        assertThat(region.tiles()).filteredOn(tile -> tile.cell().equals(cell))
                .singleElement().satisfies(tile -> {
                    assertThat(tile.terrain()).isEqualTo(terrain);
                    assertThat(tile.robotStart()).isEqualTo(robotStart);
                });
    }
}
