package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Getter
public class Day01 extends TextDaySolver {

    private final Input input;

    public Day01(InputStream inputStream) {
        super(inputStream);
        this.input = Input.of(this.puzzle);
    }

    public Day01(String input) {
        super(input);
        this.input = Input.of(this.puzzle);
    }

    record Input(List<Integer> lines) {

        record IdCount(int id, long count) {
            static Input.IdCount of(int id, long count) {
                return new Input.IdCount(id, count);
            }
        }

        static Input of(List<String> lines) {
            List<Integer> lineList = lines.stream().map(Integer::parseInt).toList();
            return new Input(lineList);
        }

        public long multiplyMostCommons(@NonNull Comparator<IdCount> comp) {
            List<IdCount> idCounts = idCounts(comp);
            log.info("multiplyMostCommons idCounts: {}", idCounts);
            return (long) idCounts.get(0).id * idCounts.get(1).id * idCounts.get(2).id;
        }

        private List<IdCount> idCounts(Comparator<IdCount> comp) {
            Map<Integer, Long> frequencyMap = lines.stream().collect(Collectors.groupingBy(
                    c -> c,
                    Collectors.counting()
            ));
            log.info("multiplyMostCommons frequencyMap: {}", frequencyMap);
            return frequencyMap
                    .entrySet().stream().map(e -> IdCount.of(e.getKey(), e.getValue()))
                    .sorted(comp)
                    .limit(3)
                    .toList();
        }

        private Comparator<IdCount> comp() {
            return Comparator.comparingLong(IdCount::count).reversed();
        }

        private Comparator<IdCount> compNotReversed() {
            return Comparator.comparingLong(IdCount::count);
        }
    }

    @Override
    public long solvePart01() {
        return this.input.multiplyMostCommons(this.input.comp());
    }

    @Override
    public long solvePart02() {
        return this.input.multiplyMostCommons(this.input.compNotReversed());
    }
}
