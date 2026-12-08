package be.bonamis.advent.year2026;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day08Test {

    @Test
    void parsesSampleInput() {
        var day = new Day08("""
                Seed: abcde
                Password start: 60
                Password length: 8
                """);

        assertThat(day.getInput()).isEqualTo(new Day08.Input("abcde", 60, 8));
    }
}
