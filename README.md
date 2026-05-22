# Assignment 4: Graph Traversal and Representation System

---

## A. Project Overview

This project implements graph traversal algorithms using an adjacency list in Java. A graph is made up of:

- **Vertices (nodes)** — the points in the graph
- **Edges (connections)** — links between the vertices

The adjacency list is used because it works well for sparse graphs and only stores existing connections.

The algorithms used in this project are:

- **BFS (Breadth-First Search)** — goes through the graph level by level
- **DFS (Depth-First Search)** — goes deep into one path before checking others

These algorithms show how graphs can be traversed in different ways depending on the structure.

---

## B. Class Descriptions

### Vertex.java
The Vertex class represents a single node in the graph with a unique id. It is used to store and identify each vertex and helps build connections between nodes. Its main purpose is to provide a simple structure for working with graph elements.

**Methods:**
- Constructor
- getId()
- toString()

---

### Edge.java
The Edge class represents a connection between two vertices: a source and a destination. It shows how nodes are linked in the graph and can represent either a directed or undirected relationship. Its main purpose is to define connections between vertices in a clear way.

**Methods:**
- Constructor
- Getters
- toString()

---

### Graph.java
The Graph class stores the graph using an adjacency list and manages all main operations. It allows adding vertices and edges, displaying the graph, and performing BFS and DFS traversals. This class is the main part of the system that connects everything together.

**Methods:**
- addVertex()
- addEdge()
- printGraph()
- bfs()
- dfs()

The Graph class is the main structure that manages all vertices and edges.

---

### Experiment.java
Runs performance tests for different graph sizes.

**Methods:**
- runTraversals()
- runMultipleTests()
- printResults()

---

## Adjacency List Representation

The graph is stored using:

```
Map<Integer, List<Integer>> adjacencyList;
```

This allows efficient storage for sparse graphs.

Each key represents a vertex (node) and the value is a list of all vertices connected to that node.

For example:

```
0 → 1, 2  
1 → 3, 4  
2 → 5, 6  
```

This means vertex 0 is connected to 1 and 2, vertex 1 is connected to 3 and 4, and so on.

The adjacency list is used because it is simple and memory efficient, especially for sparse graphs. It also makes it easy to go through neighbors when running BFS or DFS.

Compared to an adjacency matrix, it takes less space when there are not many edges.

---

## C. Algorithm Descriptions

### Breadth-First Search (BFS)

BFS goes through the graph level by level, starting from one node. It uses a queue to decide the order of visiting.

**Steps:**
1. Start from a node
2. Mark it as visited
3. Add it to a queue
4. Take next node from the queue
5. Visit its neighbors
6. Repeat until queue is empty

**Use cases:**
- Finding shortest path in simple graphs
- Social network connections
- Spreading information

**Time Complexity:** O(V + E)

---

### Depth-First Search (DFS)

DFS is a graph traversal algorithm that goes as deep as possible in one direction before going back. It uses recursion or a stack.

**Steps:**
1. Start from a node
2. Mark it as visited
3. Go to an unvisited neighbor
4. Repeat
5. If no neighbors, go back (backtrack)
6. Continue until everything is visited

**Use cases:**
- Path finding
- Cycle detection
- Maze solving

**Time Complexity:** O(V + E)

---

## D. Experimental Results

| Graph Size | BFS Time (ns) | DFS Time (ns) |
|------------|--------------|--------------|
| 10         | 979100 ns    | 371100 ns    |
| 30         | 542400 ns    | 536700 ns    |
| 100        | 1835200 ns   | 1467700 ns   |

---

## Observations

From the results, we can see a few patterns:

### Graph size
When the graph gets bigger, both BFS and DFS take more time.

- 10 vertices → fast
- 30 vertices → slower
- 100 vertices → much slower

This happens because both algorithms visit every node and edge.

---

### BFS vs DFS
The difference between BFS and DFS is not stable:

- sometimes DFS is faster
- sometimes they are almost the same

This depends on how the graph is built and how Java handles memory and recursion.

---

### Overall
Both BFS and DFS grow in a similar way when the graph becomes larger.

They both have the same complexity: **O(V + E)**

So in practice:
- neither is always faster
- differences are small and depend on structure, not the algorithm itself

---

## Analysis Questions

### 1. How does graph size affect BFS and DFS performance?

As the graph size increases, both BFS and DFS take more time because they need to visit more vertices and edges. A small graph is processed very quickly, while larger graphs take more time since there is more to explore. The increase is gradual and linear, which means both algorithms scale normally.

For a small graph (e.g., 10 vertices), traversal is almost instant because there are very few nodes and connections. For medium graphs (30 vertices), the number of operations increases noticeably, especially in queue/stack management. For large graphs (100 vertices), the difference becomes more visible because both memory usage and number of operations increase.

---

### 2. Which traversal is faster in your experiments?

In my experiments, DFS was slightly faster than BFS, but the difference was small. This happens because DFS uses recursion (stack), while BFS uses a queue with more operations. However, in most cases they perform almost the same, and the difference depends on the graph structure.

---

Yes, the results match **O(V + E)**. Both algorithms visit every vertex and edge once, so when the graph grows, the time increases in a linear way. This matches the expected theoretical complexity.

Graph structure affects traversal order because BFS and DFS work differently. BFS visits nodes level by level, while DFS goes deep into one path first. Because of this, even graphs with the same size can produce different traversal orders depending on how they are connected.

---

### 5. When is BFS preferred over DFS?

BFS is preferred when you need the shortest path or when you want to explore nodes in order of distance, like in social networks or navigation. It is useful when “closest first” matters.

---

### 6. What are the limitations of DFS?

DFS has some limitations. It does not guarantee the shortest path, and it can go very deep into one branch, sometimes exploring unnecessary paths. It can also use more memory in deep graphs because of recursion.

---

## E. Screenshots

![img.png](screenshots/img.png) 
![img_1.png](screenshots/img_1.png)
![img_2.png](screenshots/img_2.png)

---

## F. Reflection

This project helped me understand how graph traversal algorithms work in practice and how different data structures affect performance.

BFS and DFS both visit all vertices and edges, but they differ in traversal strategy: BFS explores level by level, while DFS explores deeply before backtracking.

The main challenge was implementing correct traversal logic and ensuring accurate performance measurement using System.nanoTime(). This project improved my understanding of graph structures, algorithm efficiency, and Java implementation of data structures.


---

## G. Bonus Task — Dijkstra’s Algorithm (Shortest Path)

### Overview

For the bonus task, Dijkstra’s Algorithm was implemented to find the shortest path from a starting vertex to all other vertices in the graph.

This extends the original graph implementation by adding weighted edges and enabling shortest path calculations.

---

### Changes Made

To implement Dijkstra’s Algorithm, the following updates were made to the project:

- The graph structure was extended to support **weighted edges**
- The Edge class was modified to include a **weight field**
- The adjacency list was updated to store **Edge objects instead of integers**
- A new method was implemented in Graph.java:

```
void dijkstra(int start)
```

---

### Data Structures Used

The implementation follows the allowed constraints:

- **Adjacency List with Weights** is used to store the graph
- **int[] array** is used for storing shortest distances
- **boolean[] array** is used to track visited vertices
- **Simple loops** are used for selecting minimum distance vertex
- No priority queue was used (as allowed in the task requirements)

---

### Algorithm Functionality

The Dijkstra implementation works as follows:

- The algorithm takes a starting vertex as input from the user or from the main method.
- It calculates the shortest distance from this starting vertex to all other vertices in the graph.
- During execution, it repeatedly updates (relaxes) distances by checking whether a shorter path can be found through a neighboring vertex.
- If a shorter path is found, the distance array is updated with the new smaller value.
- This process continues until all vertices have been processed and the shortest possible distances are determined.
- Finally, the program prints all computed shortest path distances in a clear format in the console.
---

### Output 

![img_3.png](screenshots/img_3.png)
![img_4.png](screenshots/img_4.png)

---

### Conclusion

This bonus task improved the original graph project by introducing weighted graphs and shortest path calculation.

It helped in understanding:

- How edge weights affect graph traversal
- How Dijkstra’s Algorithm gradually builds shortest paths
- How arrays and adjacency lists can be used instead of advanced data structures like priority queues

Overall, the implementation successfully meets all bonus task requirements and integrates smoothly into the existing graph system.