// Imports for the parameters of flood

import java.util.*;


public class Flood {

    public static void flood(WaterColor color,
                             LinkedList<Coord> flooded_list,
                             Tile[][] tiles,
                             Integer board_size) {
        HashSet<Coord> visited = new HashSet<>(flooded_list);
        boolean changed;

        do {
            changed = false;
            LinkedList<Coord> flooded_list_copy = new LinkedList<>();

            for (Coord coord : flooded_list) {
                for (Coord neighbor : coord.neighbors(board_size)) {
                    if (!visited.contains(neighbor) && tiles[neighbor.getY()][neighbor.getX()].getColor() == color) {
                        flooded_list_copy.add(neighbor);
                        visited.add(neighbor);
                        changed = true;
                    }
                }
            }
            flooded_list.addAll(flooded_list_copy);
        } while(changed);
    }

    public static void flood1(WaterColor color,
                              LinkedList<Coord> flooded_list,
                              Tile[][] tiles,
                              Integer board_size) {
        HashSet<Coord> visited = new HashSet<>(flooded_list);
        Queue<Coord> queue = new LinkedList<>(flooded_list);

        while(!queue.isEmpty()){
            Coord current = queue.remove();

            for (Coord neighbor : current.neighbors(board_size)){
                if(!visited.contains(neighbor) && tiles[neighbor.getY()][neighbor.getX()].getColor() == color){
                    queue.add(neighbor);
                    visited.add(neighbor);
                    flooded_list.add(neighbor);
                }
            }
        }
    }
}

