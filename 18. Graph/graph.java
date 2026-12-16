import java.util.*;

public class graph {
    static class Edge {
        int src;
        int dest;
        int cost;

        Edge(int src, int dest, int cost) {
            this.src = src;
            this.dest = dest;
            this.cost = cost;
        }

        @Override
        public String toString() {
            return "(" + dest + ", " + cost + ")";
        }
    }

    static void create(int[][] matrix, ArrayList<Edge>[] graph) {
        for (int i = 0; i < matrix.length; i++)
            graph[i] = new ArrayList<>();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] != 0) {
                    graph[i].add(new Edge(i, j, matrix[i][j]));
                }
            }
        }
    }
    static ArrayList<Integer> BFS(ArrayList<Edge>[] graph,int start){
        int visited[]=new int[graph.length];
        Queue<Integer> queue=new ArrayDeque<>();
        ArrayList<Integer> list=new ArrayList<>();
        queue.offer(start);
        visited[start]=1;
        while(!queue.isEmpty()){
            int k=queue.poll();
            list.add(k);
            ArrayList<Edge> al=graph[k];
            for(int i=0;i<al.size();i++){
                Edge e=al.get(i);
                if(visited[e.dest]==0){
                    queue.offer(e.dest);
                    visited[e.dest]=1;
                }
            }
        }
        return list;
    }
    
    static void DFS(ArrayList<Edge>[] graph,int start,boolean visited[],ArrayList<Integer>list){
        if(!visited[start]){
            list.add(start);
            visited[start]=true;
            ArrayList<Edge>al=graph[start];
            for(int i=0;i<al.size();i++){
                Edge e=al.get(i);
                if(!visited[e.dest]){
                    DFS(graph,e.dest,visited,list);
                }
            }
        }
    }

    static void print(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            System.out.println(i + " -> " + graph[i]);
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {0, 5, 4, 0, 0, 0},
            {5, 0, 1, 3, 0, 0},
            {4, 1, 0, 0, 2, 0},
            {0, 3, 0, 0, 0, 1},
            {0, 0, 2, 0, 0, 6},
            {0, 0, 0, 1, 6, 0}
        };

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[matrix.length];

        create(matrix, graph);
        System.out.println("Graph representation:");
        print(graph);

        System.out.println("BFS traversal starting from vertex 0:");
        ArrayList<Integer> l=BFS(graph,0);
        System.out.println(l);

        System.out.println("DFS traversal starting from vertex 3:");
        ArrayList<Integer> l1=new ArrayList<>();
        boolean visited[]=new boolean[graph.length];
        DFS(graph,3,visited,l1);
        System.out.println(l1);
    }
}