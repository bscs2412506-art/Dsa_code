import java.util.*;

public class TopologicalSort {


    static void dfs(int node, boolean[] visited,
                    Stack<Integer> stack,
                    ArrayList<ArrayList<Integer>> graph) {

        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, stack, graph);
            }
        }

        stack.push(node);
    }


    static void topologicalSort(ArrayList<ArrayList<Integer>> graph,
                                int V, char[] vertices) {

        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, visited, stack, graph);
            }
        }

        System.out.println("Topological Sort:");

        while (!stack.isEmpty()) {
            System.out.print(vertices[stack.pop()] + " ");
        }
    }

    public static void main(String[] args) {

        int V = 14;

        // Vertices
        char[] vertices = {
                'm','n','o','p','q','r','s',
                't','u','v','w','x','y','z'
        };

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }



        graph.get(0).add(4);
        graph.get(0).add(5);
        graph.get(0).add(11);

        graph.get(1).add(2);
        graph.get(1).add(4);
        graph.get(1).add(8);

        graph.get(2).add(5);
        graph.get(2).add(6);
        graph.get(2).add(9);

        graph.get(3).add(2);
        graph.get(3).add(6);
        graph.get(3).add(13);

        graph.get(5).add(8);
        graph.get(5).add(12);

        graph.get(6).add(5);
        graph.get(8).add(7);

        graph.get(9).add(10);
        graph.get(9).add(11);

        graph.get(12).add(9);

        graph.get(10).add(13);

        topologicalSort(graph, V, vertices);
    }
}