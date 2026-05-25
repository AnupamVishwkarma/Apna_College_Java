import java.util.*;
public class Graph {
    public static void main(String[] args){
        int n = 4;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        int edges[][] = {{0,1}, {0,2}, {1,2}, {1,3}, {2,3}};

        for(int i = 0; i < edges.length; i++){
            int src = edges[i][0];
            int dest = edges[i][1];
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }

        for(int i = 0; i < n; i++){
            System.out.println( i + " -> " + graph.get(i));
        }

    }
}
