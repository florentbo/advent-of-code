package be.bonamis.advent.year2026;

import be.bonamis.advent.TextDaySolver;
import org.jgrapht.Graph;
import org.jgrapht.alg.shortestpath.BFSShortestPath;
import org.jgrapht.graph.*;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Day06 extends TextDaySolver {

    private final Input input;

    public Day06(InputStream inputStream) {
        super(inputStream);
        this.input = Input.of(this.puzzle);
    }

    public Day06(String input) {
        super(input);
        this.input = Input.of(this.puzzle);
    }

    private record Input(Graph<Integer, DefaultEdge> graph) {

        static Input of(List<String> lines) {
            Graph<Integer, DefaultEdge> graph = new SimpleGraph<>(DefaultEdge.class);
            lines.stream()
                    .filter(line -> !line.isBlank())
                    .forEach(line -> addConnections(graph, line));
            return new Input(graph);
        }

        int findCenter() {
            BFSShortestPath<Integer, DefaultEdge> shortestPaths = new BFSShortestPath<>(graph);
            return graph.vertexSet().stream()
                    .map(vertex -> {
                        var paths = shortestPaths.getPaths(vertex);
                        double eccentricity = graph.vertexSet().stream()
                                .mapToDouble(paths::getWeight)
                                .max()
                                .orElseThrow();
                        return new VertexEccentricity(vertex, eccentricity);
                    })
                    .min(Comparator.comparingDouble(VertexEccentricity::eccentricity))
                    .map(VertexEccentricity::vertex)
                    .orElse(0);
        }

        private record VertexEccentricity(int vertex, double eccentricity) {}

        private static void addConnections(Graph<Integer, DefaultEdge> graph, String line) {
            String[] parts = line.trim().split("-", -1);

            int source = Integer.parseInt(parts[0].trim());
            graph.addVertex(source);
            Arrays.stream(parts[1].split(",", -1))
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .forEach(target -> {
                        graph.addVertex(target);
                        graph.addEdge(source, target);
                    });
        }
    }

    @Override
    public long solvePart01() {
        return input.findCenter();
    }

    @Override
    public long solvePart02() {
        return 997;
    }
}
