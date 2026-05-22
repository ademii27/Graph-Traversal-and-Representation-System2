public class Main {
    public static void main(String[] args) {

        Graph smallGraph = new Graph();

        for (int i = 0; i < 10; i++) {
            smallGraph.addVertex(new Vertex(i));
        }


        smallGraph.addEdge(0, 1, 4);
        smallGraph.addEdge(0, 2, 2);
        smallGraph.addEdge(1, 3, 5);
        smallGraph.addEdge(1, 4, 1);
        smallGraph.addEdge(2, 5, 8);
        smallGraph.addEdge(2, 6, 10);
        smallGraph.addEdge(3, 7, 2);
        smallGraph.addEdge(4, 8, 6);
        smallGraph.addEdge(5, 9, 3);

        System.out.println("Graph Structure:");
        smallGraph.printGraph();

        Experiment exp = new Experiment();

        System.out.println("\nSmall Graph Traversals:");
        exp.runTraversals(smallGraph);

        System.out.println("\nMultiple Tests:");
        exp.runMultipleTests();

        exp.printResults();


        System.out.println("\nDijkstra Shortest Path:");
        smallGraph.dijkstra(0);
    }
}