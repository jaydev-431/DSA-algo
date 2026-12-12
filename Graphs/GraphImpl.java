package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GraphImpl {

	static class Edge{
		int src;
		int dest;
		int weight;
		Edge(int src,int dest,int weight){
			this.src = src ;
			this.dest = dest;
			this.weight = weight ;
		}
		   @Override
	        public String toString() {
	            return " source: " + src +
	                   " -> Dest: " + dest +
	                   " weight: " + weight;
	        }
	}
	
	public static void main(String args[]) {
		int v = 5 ;
		ArrayList<Edge>[] graph = new ArrayList[v] ;
		GraphImpl g = new GraphImpl();
		g.createGraph(graph);
		
		
	}
	public void createGraph(ArrayList<Edge> graph[]) {
		int v = 5 ;
		for(int i=0 ;i<v;i++) {
			graph[i] = new ArrayList<>();
		}
		graph[0].add(new Edge(0,1,5));
		
		graph[1].add(new Edge(1, 0, 5));
		graph[1].add(new Edge(1,2,1));
		graph[1].add(new Edge(1,3,3));
		
		graph[2].add(new Edge(2,1,1));
		graph[2].add(new Edge(2,4,4));
		
		graph[3].add(new Edge(3,1,1));
		graph[3].add(new Edge(3,2,1));
		
		graph[4].add(new Edge(4,2,2));
		
		for(int i=0 ; i<graph.length ; i++) {
			System.out.println("->");
			for(int j=0 ;j<graph[i].size(); j++) {
			Edge e = graph[i].get(j);
			System.out.print("dest: "+e.dest);
			}
		}
		System.out.println("BFS Traversal");
		BFS(graph);
	}
//	similar to level order traversal
	public void BFS( ArrayList<Edge>[]  graph) {
		int v =5 ;
		boolean[] visited = new boolean[graph.length];
		Queue<Integer> que = new LinkedList<>() ;
		que.add(0); // starting from source. 
		while(!que.isEmpty()) {
			int curr = que.remove();
			if(!visited[curr]) {
				System.out.println(curr);
				visited[curr] = true ;
				for(int i=0 ;i<graph[curr].size();i++) {
					Edge e = graph[curr].get(i);
					que.add(e.dest); // adding neighbours to the que .
					System.out.print(e);
				}
			}
		}
	}
	public void DFS(ArrayList<Edge>[] graph) {
		
	}
}
