package world;

import java.util.ArrayList;
import java.util.List;

public record Coordinate(int x, int y) {

    public List<Coordinate> getNeighbors() {
        List<Coordinate> neighbors = new ArrayList<>();
        for (int dx = -1 ; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) {
                    continue;
                }
                neighbors.add(new Coordinate(x+dx, y+dy));
            }
        }
        return neighbors;
    }
}
