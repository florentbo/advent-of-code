package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.InputStream;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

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
            return new Input(lines.get(0).toCharArray());
        }


    }

    @Override
    public long solvePart01() {
        //roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv
        //return thislineList.input.multiplyMostCommons(this.input.comp());
        String colors = "roygbv";
        String path = IntStream.range(1, 2000).mapToObj(i -> colors).collect(Collectors.joining());
        log.debug("solvePart01: colors={}, path={}", colors, path);
        long totalDistance = 0;
        int position = 0;
        for (char toFind : input.program) {
            log.debug("solvePart01: toFind={}, path={}", toFind, path);
            int startInclusive = position + 1;
            int first = IntStream.range(startInclusive, path.length()).filter(i -> toFind == path.charAt(i)).findFirst().orElseThrow();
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
        return 9991;
    }
}
