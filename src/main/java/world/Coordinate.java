package world;

import java.util.ArrayList;
import java.util.List;

public record Coordinate(int x, int y) {

    public List<Coordinate> getNeighbors() {
        List<Coordinate> neighbors = new ArrayList<>();
        neighbors.add(new Coordinate(x + 1, y));
        neighbors.add(new Coordinate(x - 1, y));
        neighbors.add(new Coordinate(x, y + 1));
        neighbors.add(new Coordinate(x, y - 1));
        return neighbors;
    }
}
