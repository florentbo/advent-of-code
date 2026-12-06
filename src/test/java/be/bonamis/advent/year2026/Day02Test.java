package be.bonamis.advent.year2026;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class Day02Test {

    @Test
    void solvePart01() {
        Day02 day = new Day02("obbvb");
        assertThat(day.solvePart01()).isEqualTo(16);
    }

    @Test
    void solvePart01d() {
        Day02 day = new Day02("roygbv");
        assertThat(day.solvePart01()).isEqualTo(11);
    }

    @Test
    void solvePart01b() {
        Day02 day = new Day02("vbgyor");
        assertThat(day.solvePart01()).isEqualTo(30);
    }

    @Test
    void solvePart01c() {
        Day02 day = new Day02("vvvvvv");
        assertThat(day.solvePart01()).isEqualTo(35);
    }

    @ParameterizedTest
    @CsvSource({
            "rybryb, 32",
            "vrvbvg, 33",
            "groovyyoyo, 55",
            "roygbvroygbvroygbv, 103"
    })
    void solvePart02(String program, long expectedDistance) {
        Day02 day = new Day02(program);
        assertThat(day.solvePart02()).isEqualTo(expectedDistance);
    }

}
