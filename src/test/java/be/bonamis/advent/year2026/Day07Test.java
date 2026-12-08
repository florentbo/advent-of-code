package be.bonamis.advent.year2026;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class Day07Test {

    private static final String INPUT = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """;

    @Test
    void parsesInstructionsAsAnUnorderedSet() {
        Set<Day07.Instruction> instructions =
                Day07.Input.of(INPUT).instructions();
        assertThat(instructions)
                .containsExactlyInAnyOrder(
                        Day07.Instruction.at("A", 10606, 13707),
                        Day07.Instruction.from("B", 17, -161, "A"),
                        Day07.Instruction.from("C", -91, 60, "D"),
                        Day07.Instruction.at("E", 10379, 13888),
                        Day07.Instruction.from("G", 0, 0, "H"),
                        Day07.Instruction.between("SHOVEL", "F", "C"),
                        Day07.Instruction.at("F", 9960, 13817),
                        Day07.Instruction.between("D", "E", "B"));
    }

    @Test
    void findsTheCoordinatesGivenDirectly() {
        assertThat(Day07.Input.of(INPUT).positionOf("A"))
                .isEqualTo(new Day07.Position(10606, 13707));
    }

    @Test
    void appliesAnOffsetFromAnotherPosition() {
        assertThat(Day07.Input.of(INPUT).positionOf("B"))
                .isEqualTo(new Day07.Position(10623, 13546));
    }

    @Test
    void findsTheMidpointBetweenTwoPositions() {
        assertThat(Day07.Input.of(INPUT).positionOf("D"))
                .isEqualTo(new Day07.Position(10501, 13717));
    }

    @Test
    void findsTheShovelPositionThroughTheInstructionSet() {
        assertThat(Day07.Input.of(INPUT).positionOf("SHOVEL"))
                .isEqualTo(new Day07.Position(10185, 13797));
    }

    private static final String PART_TWO_CLUES = """
            A is between X and Y
            Y is +6,+8 from X
            """;

    @Test
    void findsXByCombiningClues() {
        assertThat(Day07.Input.of(INPUT + PART_TWO_CLUES).positionFromEquations())
                .isEqualTo(new Day07.Position(10603, 13703));
    }

    @Test
    void runsThroughTheDayInputStreamConstructor() {
        var solver = new Day07(new ByteArrayInputStream(
                (INPUT + "X is at 10603,13703\n").getBytes(StandardCharsets.UTF_8)));

        assertThat(solver.solvePart01()).isZero();
        assertThat(solver.solvePart02()).isZero();
    }
}
