package taskFour;

import taskFour.graph.Graph;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;

public class TeamBuilding {

    private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        new TeamBuilding();
    }

    //O(n*3^(n/3) + m)
    public TeamBuilding() {
        int[] nAndM = parseInput(getInputLine());
        int n = nAndM[0];
        int m = nAndM[1];

        //-------------------------------O(n + m)--------------------------------------
        Integer[][] edges = Arrays.stream(getEdgeSet(m))
                .map(edge -> new Integer[]{edge[0], edge[1]})
                .toArray(Integer[][]::new);
        Integer[] vertices = IntStream.range(1, n + 1).boxed().toArray(Integer[]::new);
        Graph<Integer> graph = new Graph<>(vertices, edges);
        //-----------------------------------------------------------------------------

        //-------------------------------O(n*3^(n/3))----------------------------------
        List<Set<Integer>> clusters = graph.getTwoClusters();
        if (clusters == null) {
            System.out.println(-1);
        } else {
            Set<Integer> firstCluster = clusters.get(0);
            Set<Integer> secondCluster = clusters.get(1);
            System.out.println(firstCluster.size());
            firstCluster.forEach(v -> System.out.print(v + " "));
            System.out.println();
            secondCluster.forEach(v -> System.out.print(v + " "));
        }
    }

    public int[][] getEdgeSet(int size) {
        int[][] edges = new int[size][2];
        for (int i = 0; i < size; i++) {
            edges[i] = parseInput(getInputLine());
        }
        return edges;
    }

    public int[] parseInput(String inputLine) {
        String[] edge = inputLine.split("\s");
        int a = Integer.parseInt(edge[0]);
        int b = Integer.parseInt(edge[1]);
        return new int[] {a, b};
    }

    public String getInputLine() {
        String inputLine = null;
        try {
            inputLine = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return inputLine;
    }
}
