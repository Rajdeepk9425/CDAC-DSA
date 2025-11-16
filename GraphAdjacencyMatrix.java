package in.blr.cdac.sorting;

public class GraphAdjacencyMatrix {
	
	int vertex;
	int matrix[][];

	public GraphAdjacencyMatrix(int vertex) {
		this.vertex = vertex;
		matrix = new int[vertex][vertex];
	}

	public void addEdge(int source, int destination) {
		// "1" represents an edge
		matrix[source][destination] = 1;

		// for undirected graph, a reverse edge also to be established
//		matrix[destination][source] = 1;
	}

	public void printGraph() {
		System.out.println("Adjacency Matrix");
		System.out.println("================");
		for (int i = 0; i < vertex; i++) {
			for (int j = 0; j <vertex ; j++) {
				System.out.print(matrix[i][j]+ " ");
			}
			System.out.println();
		}
		System.out.println();
		System.out.println("Vertices and their neighbours");
		System.out.println("=============================");
		for (int i = 0; i < vertex; i++) {
			System.out.print("Vertex " + i + " is connected to: ");
			for (int j = 0; j <vertex ; j++) {
				if(matrix[i][j]==1){
					System.out.print(j + " ");
				}
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		
		GraphAdjacencyMatrix graph = new GraphAdjacencyMatrix(6);
		
		graph.addEdge(1, 0);
		graph.addEdge(1, 5);
		graph.addEdge(1, 3);
		graph.addEdge(1, 4);
		graph.addEdge(0, 2);
		graph.addEdge(0, 4);
		graph.addEdge(0, 3);
		graph.addEdge(2, 4);
		graph.addEdge(4, 3);
		graph.addEdge(3, 5);
		
		graph.printGraph();
	}
}
