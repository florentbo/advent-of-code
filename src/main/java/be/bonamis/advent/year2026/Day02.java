package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.util.*;
import java.util.stream.*;

@Slf4j
@Getter
public class Day02 extends TextDaySolver {

    private final Input input;

    public Day02(InputStream inputStream) {
        super(inputStream);
        this.input = Input.of(this.puzzle);
    }

    public Day02(String input) {
        super(input);
        this.input = Input.of(this.puzzle);
    }

    record Input(char[] program) {


        static Input of(List<String> lines) {
            return new Input(lines.getFirst().toCharArray());
        }


    }

    @Override
    public long solvePart01() {
        return distance(input.program);
    }

    private long distance(char[] program) {
        String colors = "roygbv";
        String path = IntStream.range(1, 2000).mapToObj(_ -> colors).collect(Collectors.joining());
        log.debug("solvePart01: colors={}, path={}", colors, path);
        long totalDistance = 0;
        int position = 0;
        for (char toFind : program) {
            log.debug("solvePart01: toFind={}, path={}", toFind, path);
            int startInclusive = position + 1;
            int first = IntStream.range(startInclusive, path.length())
                    .filter(i -> toFind == path.charAt(i))
                    .findFirst().orElseThrow();
            log.debug("solvePart01: first={}, position={}", first, position);
            int distance = first - startInclusive + 1;
            totalDistance += distance;
            position = first;
            log.debug("solvePart01: first={}, position={}, distance={}", first, position, distance);
        }

        return totalDistance;
    }

    @Override
    public long solvePart02() {
        String colors = "roygbv";
        String path = IntStream.range(1, 2000).mapToObj(_ -> colors).collect(Collectors.joining());
        log.debug("solvePart02: colors={}, path={}", colors, path);
        int position = 0;
        int startInclusive = position + 1;
        var instructions = new ArrayList<FurthestInstruction>();
        for (char toFind : input.program) {
            log.debug("solvePart02: toFind={}, path={}", toFind, path);
            int first = IntStream.range(startInclusive, path.length())
                    .filter(i -> toFind == path.charAt(i))
                    .findFirst().orElseThrow();
            log.debug("solvePart02: first={}, position={}", first, position);
            int distance = first - startInclusive + 1;
            log.debug("solvePart02: first={}, position={} , distance={}", first, position, distance);
            instructions.add(FurthestInstruction.of(toFind, distance));
        }
        instructions.sort(Comparator.comparingInt(FurthestInstruction::distance).reversed());
        char[] reordered = instructions.stream()
                .map(instruction -> String.valueOf(instruction.color()))
                .collect(Collectors.joining())
                .toCharArray();

        return distance(reordered);

    }

    record FurthestInstruction(char color, int distance) {
        static FurthestInstruction of(char color, int distance) {
            return new FurthestInstruction(color, distance);
        }
    }
}
