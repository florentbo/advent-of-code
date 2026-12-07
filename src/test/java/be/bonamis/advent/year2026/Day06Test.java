package be.bonamis.advent.year2026;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class Day06Test {

    private static final String INPUT = """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """;

    @Test
    void solvePart01() {
        assertThat(new Day06(INPUT).solvePart01()).isEqualTo(6);
    }

    @Test
    void solvePart02() {
        assertThat(new Day06(INPUT).solvePart02()).isEqualTo(997);
    }
}
