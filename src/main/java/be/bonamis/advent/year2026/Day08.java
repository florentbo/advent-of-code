package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import lombok.Getter;

import java.io.InputStream;
import java.util.List;

@Getter
public class Day08 extends TextDaySolver {

    private final Input input;

    public Day08(InputStream inputStream) {
        super(inputStream);
        this.input = Input.of(this.puzzle);
    }

    public Day08(String input) {
        super(input);
        this.input = Input.of(this.puzzle);
    }

    record Input(String seed, int passwordStart, int passwordLength) {
        static Input of(List<String> lines) {
            return new Input(
                    value(lines.get(0)),
                    Integer.parseInt(value(lines.get(1))),
                    Integer.parseInt(value(lines.get(2))));
        }

        private static String value(String line) {
            return line.substring(line.indexOf(':') + 1).strip();
        }
    }

    @Override
    public long solvePart01() {
        return 0;
    }

    @Override
    public long solvePart02() {
        return 0;
    }
}
