package be.bonamis.advent.year2026;

import be.bonamis.advent.year2025.Day10;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class Day01Test {
    private static final String INPUT =
            """
                    57
                    57
                    55
                    57
                    76
                    78
                    57
                    45
                    43
                    78
                    43
                    76
                    43
                    78
                    57
                    45
                    57
                    76
                    43
                    43
                    76
                    """;

    @Test
    void solvePart01() {
        Day01 day10 = new Day01(INPUT);
        assertThat(day10.solvePart01()).isEqualTo(186276);
    }

    @Test
    void solvePart02() {
        Day01 day10 = new Day01(INPUT);
        assertThat(day10.solvePart02()).isEqualTo(193050);
    }

    @Test
    void getInput() {
        Day01 day10 = new Day01(INPUT);
        assertThat(day10.getInput().lines()).hasSize(21);
    }
}