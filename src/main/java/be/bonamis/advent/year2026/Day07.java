package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.util.List;
import java.util.Set;

@Slf4j
public class Day07 extends TextDaySolver {

    private final Input input;

    public Day07(InputStream inputStream) {
        super(inputStream);
        this.input = Input.of(String.join("\n", this.puzzle));
    }

    public Day07(String input) {
        super(input);
        this.input = Input.of(input);
    }

    public sealed interface Instruction
            permits Instruction.At, Instruction.From, Instruction.Between {
        static At at(String name, long x, long y) {
            return new At(name, x, y);
        }

        static From from(String name, long dx, long dy, String reference) {
            return new From(name, dx, dy, reference);
        }

        static Between between(String name, String first, String second) {
            return new Between(name, first, second);
        }

        record At(String name, long x, long y) implements Instruction {}

        record From(String name, long dx, long dy, String reference) implements Instruction {}

        record Between(String name, String first, String second) implements Instruction {}
    }

    public record Input(Set<Instruction> instructions) {

        public static Input of(String input) {
            return of(input.lines().toList());
        }

        public static Input of(List<String> lines) {
            return new Input(Set.copyOf(lines.stream()
                    .filter(line -> !line.isBlank())
                    .map(String::trim)
                    .map(Input::parseInstruction)
                    .toList()));
        }

        private static Instruction parseInstruction(String line) {
            String[] parts = line.strip().split("\\s+");
            return switch (parts[2]) {
                case "at" -> {
                    String[] coordinates = parts[3].split(",");
                    yield Instruction.at(parts[0], Long.parseLong(coordinates[0]),
                            Long.parseLong(coordinates[1]));
                }
                case "between" -> Instruction.between(parts[0], parts[3], parts[5]);
                default -> {
                    String[] offset = parts[2].split(",");
                    yield Instruction.from(parts[0], Long.parseLong(offset[0]),
                            Long.parseLong(offset[1]), parts[4]);
                }
            };
        }
    }

    @Override
    public long solvePart01() {
        log.info("solve part01 instructions: {}", input.instructions.size());

        return 0;
    }

    @Override
    public long solvePart02() {
        return 0;
    }
}
