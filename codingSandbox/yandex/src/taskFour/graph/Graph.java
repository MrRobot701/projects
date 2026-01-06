package taskFour.graph;

import java.util.*;

public class Graph<T> {

    private final Map<T, Set<T>> graph;
    private Set<T> clique;
    private List<Set<T>> maximalCliques;

    //Graph creation complexity is O(n + m)
    public Graph(T[] vertices, T[][] edges) {
        graph = new HashMap<>();
        Set<T> neighbors;
        for (T[] edge: edges) {
            for (int i = 0; i < edge.length; i++) {
                if (graph.containsKey(edge[i])) {
                    neighbors = graph.get(edge[i]);
                    neighbors.add(edge[(i + 1)%edge.length]);
                } else {
                    neighbors = new HashSet<>();
                    neighbors.add(edge[(i + 1)%edge.length]);
                    graph.put(edge[i], neighbors);
                }
            }
        }
        for (T vertex: vertices) {
            if (!graph.containsKey(vertex)) {
                graph.put(vertex, new HashSet<>());
            }
        }
    }

    //O(n*3^(n/3)) + O(n^3) + O(n) = O(n*3^(n/3))
    public List<Set<T>> getTwoClusters() {
        generateMaximalCliques();
        System.out.println(maximalCliques);
        List<Set<T>> independentCliques = getIndependentMaximalCliques();
        System.out.println(independentCliques);
        List<Set<T>> clusters = new ArrayList<>(2);
        if (independentCliques.isEmpty()) {
            if (maximalCliques.size() == 2) {
                Set<T> firstCluster = new HashSet<>(maximalCliques.get(0));
                Set<T> secondCluster = difference(maximalCliques.get(1), firstCluster);
                clusters.add(firstCluster);
                clusters.add(secondCluster);
                return clusters;
            }
        } else if (independentCliques.size() == 2){
            Set<T> independentUnion = union(independentCliques.get(0), independentCliques.get(1));
            if (independentUnion.containsAll(graph.keySet())) {
                clusters.add(independentCliques.get(0));
                clusters.add(independentCliques.get(1));
                return clusters;
            }
        }
        return null;
    }

    //O(n^3)
    private List<Set<T>> getIndependentMaximalCliques() {
        List<Set<T>> independentCliques = new ArrayList<>(maximalCliques.size());
        boolean hasNoIntersectionWithSomeone = false;
        for (int i = 0; i < maximalCliques.size(); i++) {
            Set<T> clique = maximalCliques.get(i);
            for (int j = i + 1; j < maximalCliques.size(); j++) {
                Set<T> anotherClique = maximalCliques.get(j);
                if (intersection(clique, anotherClique).isEmpty()) {
                    hasNoIntersectionWithSomeone = true;
                    if (independentCliques.isEmpty()) {
                        independentCliques.add(new HashSet<>(anotherClique));
                    } else if (independentCliques.stream()
                            .allMatch(v -> intersection(v,anotherClique).isEmpty())) {
                        independentCliques.add(anotherClique);
                    }
                }
            }
            if (hasNoIntersectionWithSomeone) {
                independentCliques.add(new HashSet<>(maximalCliques.get(i)));
                hasNoIntersectionWithSomeone = false;
            }
        }
        return independentCliques;
    }

    //The worst-case time complexity of generateMaximalCliques
    //is O(n*3^(n/3)) for an n-vertex graph
    public void generateMaximalCliques() {
        maximalCliques = new ArrayList<>();
        clique = new HashSet<>();
        Set<T> V = new HashSet<>(graph.keySet());
        expand(V, new HashSet<>(V));
    }

    private void expand(Set<T> subgraph, Set<T> candidates) {
        if (subgraph.isEmpty()) {
            //O(n)
            maximalCliques.add(new HashSet<>(clique));
        } else {
            Set<T> pivotNeighbors = getLargestNeighborhood(subgraph, candidates);
            for (T q: difference(candidates, pivotNeighbors)) {
                clique.add(q);
                Set<T> neighborsOfQ = neighbors(q);
                this.expand(intersection(subgraph, neighborsOfQ), intersection(candidates, neighborsOfQ));
                candidates.remove(q);
                clique.remove(q);
            }
        }
    }

    private Set<T> getLargestNeighborhood(Set<T> subgraph, Set<T> candidates) {
        Set<T> largestNeighborhood = null;
        Set<T> neighborhood;
        int maxOrder = -1;
        int order;
        for (T vertex: subgraph) {
            neighborhood = neighbors(vertex);
            order = intersection(candidates, neighborhood).size();
            if (maxOrder < order) {
                maxOrder = order;
                largestNeighborhood = neighborhood;
            }
        }
        return largestNeighborhood;
    }

    private Set<T> neighbors(T vertex) {
        return graph.get(vertex);
    }

    private Set<T> difference(Set<T> A, Set<T> B) {
        Set<T> result = new HashSet<>(A);
        result.removeAll(B);
        return result;
    }

    private Set<T> intersection(Set<T> A, Set<T> B) {
        Set<T> result = new HashSet<>(A);
        result.retainAll(B);
        return result;
    }

    private Set<T> union(Set<T> A, Set<T> B) {
        Set<T> result = new HashSet<>(A);
        result.addAll(B);
        return result;
    }

    public List<Set<T>> getMaximalCliques() {
        return maximalCliques;
    }

    @Override
    public String toString() {
        return graph.toString();
    }
}
