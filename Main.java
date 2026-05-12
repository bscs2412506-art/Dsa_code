import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        int vertices = 4;

        int[][] matrix = {
                {0,1,1,1},
                {1,0,1,1},
                {1,1,0,1},
                {1,1,1,0}
        };

        System.out.println("Adjacency Matrix:");

        for(int i=0;i<vertices;i++) {
            for(int j=0;j<vertices;j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }


        ArrayList<Integer>[] list = new ArrayList[vertices];

        for(int i=0;i<vertices;i++) {
            list[i] = new ArrayList<>();
        }

        list[0].add(1);
        list[0].add(2);
        list[0].add(3);

        list[1].add(0);
        list[1].add(2);
        list[1].add(3);

        list[2].add(0);
        list[2].add(1);
        list[2].add(3);

        list[3].add(0);
        list[3].add(1);
        list[3].add(2);

        System.out.println("\nAdjacency List:");

        for(int i=0;i<vertices;i++) {

            System.out.print(i + " -> ");

            for(int neighbor : list[i]) {
                System.out.print(neighbor + " ");
            }

            System.out.println();
        }
    }
}