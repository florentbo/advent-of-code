package be.bonamis.advent.year2026;

import be.bonamis.advent.year2026.Day03.Cell;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

class Day03Test {

    @Test
    void loadsSampleGrid() {
        var input = Day03Test.class.getResourceAsStream("/2026/03/2026_03_03_code.txt");
        assertThat(input).as("Day 03 fixture").isNotNull();

        var day = new Day03(input);

        assertThat(Arrays.stream(day.getGrid().getData()).map(String::new).toList())
                .containsExactly(".#..#", ".....", ".....", ".#..#", ".....");
    }

    @Test
    void findsSampleTreesInRowOrder() {
        var input = Day03Test.class.getResourceAsStream("/2026/03/2026_03_03_code.txt");
        assertThat(input).as("Day 03 fixture").isNotNull();

        var day = new Day03(input);

        assertThat(day.treePositions()).containsExactly(
                Cell.at(1, 0), Cell.at(4, 0),
                Cell.at(1, 3), Cell.at(4, 3));
    }

    @ParameterizedTest
    @CsvSource({
            "2026_03_03_code.txt, 1",
            "2026_03_11_code.txt, 5",
            "2026_03_13_code.txt, 30"
    })
    void countsSquaresInSample(String filename, long expectedCount) {
        var input = Day03Test.class.getResourceAsStream("/2026/03/" + filename);
        assertThat(input).as("Day 03 fixture %s", filename).isNotNull();

        var day = new Day03(input);
        assertThat(day.solvePart01()).isEqualTo(expectedCount);
    }

    @ParameterizedTest
    @CsvSource({
            "2026_03_02_code.txt, 1",
            "2026_03_03_code.txt, 1",
            "2026_03_14_code.txt, 1",
            "2026_03_15_code.txt, 1",
            "2026_03_16_code.txt, 1"
    })
    void countsPart2SquaresInSample(String filename, long expectedCount) {
        var input = Day03Test.class.getResourceAsStream("/2026/03/" + filename);
        assertThat(input).as("Day 03 fixture %s", filename).isNotNull();

        var day = new Day03(input);
        assertThat(day.solvePart02()).isEqualTo(expectedCount);
    }
}
