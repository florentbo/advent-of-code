package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.linear.MatrixUtils;
import org.apache.commons.math3.linear.SingularValueDecomposition;

import java.io.InputStream;
import java.util.*;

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

        Position positionFromEquations() {
            var equations = instructions.stream().map(Equation::from).toList();
            var names = equations.stream()
                    .flatMap(equation -> equation.terms().keySet().stream())
                    .distinct()
                    .toList();
            var coefficients = MatrixUtils.createRealMatrix(equations.stream()
                    .map(equation -> names.stream()
                            .mapToDouble(name -> equation.terms().getOrDefault(name, 0))
                            .toArray())
                    .toArray(double[][]::new));
            var rightHandSide = MatrixUtils.createRealMatrix(equations.stream()
                    .map(equation -> new double[]{equation.x(), equation.y()})
                    .toArray(double[][]::new));

            var solution = new SingularValueDecomposition(coefficients).getSolver().solve(rightHandSide);
            int target = names.indexOf("X");
            // shortcut: the puzzle gives a unique integer X; check rank and residuals for other inputs.
            return new Position(Math.round(solution.getEntry(target, 0)),
                    Math.round(solution.getEntry(target, 1)));
        }

        public Position positionOf(String name) {
            var byName = new HashMap<String, Instruction>();
            instructions.forEach(instruction -> byName.put(instructionName(instruction), instruction));
            return positionOf(name, byName, new HashMap<>());
        }

        private static Position positionOf(
                String name, Map<String, Instruction> instructions, Map<String, Position> positions) {
            if (positions.containsKey(name)) {
                return positions.get(name);
            }

            Position position = switch (instructions.get(name)) {
                case Instruction.At at -> new Position(at.x(), at.y());
                case Instruction.From from -> positionOf(from.reference(), instructions, positions)
                        .add(from.dx(), from.dy());
                case Instruction.Between between -> positionOf(between.first(), instructions, positions)
                        .midpoint(positionOf(between.second(), instructions, positions));
            };
            positions.put(name, position);
            return position;
        }

        private static String instructionName(Instruction instruction) {
            return switch (instruction) {
                case Instruction.At at -> at.name();
                case Instruction.From from -> from.name();
                case Instruction.Between between -> between.name();
            };
        }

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

    private record Equation(Map<String, Integer> terms, long x, long y) {
        private static Equation from(Instruction instruction) {
            var terms = new HashMap<String, Integer>();
            return switch (instruction) {
                case Instruction.At at -> {
                    terms.put(at.name(), 1);
                    yield new Equation(terms, at.x(), at.y());
                }
                case Instruction.From from -> {
                    terms.put(from.name(), 1);
                    terms.merge(from.reference(), -1, Integer::sum);
                    yield new Equation(terms, from.dx(), from.dy());
                }
                case Instruction.Between between -> {
                    terms.put(between.name(), 2);
                    terms.merge(between.first(), -1, Integer::sum);
                    terms.merge(between.second(), -1, Integer::sum);
                    yield new Equation(terms, 0, 0);
                }
            };
        }
    }

    public record Position(long x, long y) {
        Position add(long dx, long dy) {
            return new Position(x + dx, y + dy);
        }

        Position midpoint(Position other) {
            return new Position((x + other.x) / 2, (y + other.y) / 2);
        }
    }

    @Override
    public long solvePart01() {
        Position shovel = input.positionOf("SHOVEL");
        log.info("solve part01 SHOVEL position: {},{}", shovel.x(), shovel.y());

        return 0;
    }

    @Override
    public long solvePart02() {
        Position position = input.positionFromEquations();
        log.info("solve DAY 7 part02 X position: {},{}", position.x(), position.y());
        return 0;
    }
}
