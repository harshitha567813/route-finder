import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Graph graph = new Graph();
        Dijkstra dijkstra = new Dijkstra();

        while (true) {

            System.out.println("\n1 Add City");
            System.out.println("2 Connect Cities");
            System.out.println("3 Show Routes");
            System.out.println("4 Find Shortest Route");
            System.out.println("5 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter city name: ");
                    String city = sc.nextLine();
                    graph.addCity(city);
                    break;

                case 2:
                    System.out.print("Enter source city: ");
                    String src = sc.nextLine();

                    System.out.print("Enter destination city: ");
                    String dest = sc.nextLine();

                    System.out.print("Enter distance: ");
                    int dist = sc.nextInt();
                    sc.nextLine();

                    graph.addRoute(src, dest, dist);
                    break;

                case 3:
                    graph.showGraph();
                    break;

                case 4:
                    System.out.print("Enter start city: ");
                    String start = sc.nextLine();

                    System.out.print("Enter destination city: ");
                    String end = sc.nextLine();

                    dijkstra.shortestPath(graph, start, end);
                    break;

                case 5:
                    return;
            }
        }
    }
}