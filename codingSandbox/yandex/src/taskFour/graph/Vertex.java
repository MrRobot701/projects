package taskFour.graph;

import java.util.Objects;

public class Vertex {

    private final int value;
    private Vertex[] neighbors;

    public Vertex(int value) {
        this.value = value;
    }

    public Vertex(int value, Vertex[] neighbors) {
        this.value = value;
        this.neighbors = neighbors;
    }

    public int getValue() { return value; }
    public Vertex[] getNeighbors() {
        return neighbors;
    }
    public void setNeighbors(Vertex[] neighbors) {
        this.neighbors = neighbors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vertex vertex = (Vertex) o;
        return value == vertex.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
