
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
        for (int i = 0; i < matrix.length; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] != 0) {
                    graph[i].add(new Edge(i, j, matrix[i][j]));
                }
            }
        }
    }

    static void BFS(ArrayList<Edge>[] graph, int start, ArrayList<Integer> list, int visited[]) {
        if (visited[start] == 0) {
            BFS_Util(graph, start, list, visited);
        }

        for (int i = 0; i < graph.length; i++) {
            if (visited[i] == 0) {
                BFS_Util(graph, i, list, visited);
            }
        }
    }

    static void BFS_Util(ArrayList<Edge>[] graph, int start, ArrayList<Integer> list, int visited[]) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        visited[start] = 1;

        while (!queue.isEmpty()) {
            int k = queue.poll();
            list.add(k);
            ArrayList<Edge> al = graph[k];

            for (int i = 0; i < al.size(); i++) {
                Edge e = al.get(i);

                if (visited[e.dest] == 0) {
                    queue.offer(e.dest);
                    visited[e.dest] = 1;
                }
            }
        }
    }

    static void DFS(ArrayList<Edge>[] graph, int start, boolean visited[], ArrayList<Integer> list) {
        if (!visited[start]) {
            DFS_Util(graph, start, visited, list);
        }

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                DFS_Util(graph, i, visited, list);
            }
        }
    }

    static void DFS_Util(ArrayList<Edge>[] graph, int start, boolean visited[], ArrayList<Integer> list) {
        if (!visited[start]) {
            list.add(start);
            visited[start] = true;
            ArrayList<Edge> al = graph[start];

            for (int i = 0; i < al.size(); i++) {
                Edge e = al.get(i);

                if (!visited[e.dest]) {
                    DFS_Util(graph, e.dest, visited, list);
                }
            }
        }
    }

    static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest, boolean visited[]) {
        if (src == dest) {
            return true;
        }

        visited[src] = true;
        ArrayList<Edge> al = graph[src];

        for (int i = 0; i < al.size(); i++) {
            Edge e = al.get(i);

            if (!visited[e.dest]) {
                if (hasPath(graph, e.dest, dest, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    static void print(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            System.out.println(i + " -> " + graph[i]);
        }
    }

    static boolean cycle_detection(ArrayList<Edge>[] graph) {
        boolean visited[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (cycle_util(graph, i, visited, -1)) {
                return true;
            }
        }
        return false;
    }

    static boolean cycle_util(ArrayList<Edge>[] graph, int src, boolean visited[], int parent) {
        if (visited[src]) {
            return false;
        }
        ArrayList<Edge> l = graph[src];
        visited[src] = true;
        for (int i = 0; i < l.size(); i++) {
            Edge e = l.get(i);
            if (!visited[e.dest]) {
                if (cycle_util(graph, e.dest, visited, src)) {
                    return true;
                }
            } else if (e.dest != parent) {
                return true;
            }
        }
        return false;
    }

    static boolean bipartite(ArrayList<Edge>[] graph, int color[]) {
        for (int i = 0; i < color.length; i++) {
            color[i] = -1;
        }
        for (int i = 0; i < graph.length; i++) {
            if (color[i] == -1) {
                if (!bipartite_util(graph, color, i)) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean bipartite_util(ArrayList<Edge>[] graph, int[] color, int start) {
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        color[start] = 0;

        while (!queue.isEmpty()) {
            int k = queue.poll();

            if (color[k] == 1) {
                ArrayList<Edge> al = graph[k];

                for (int i = 0; i < al.size(); i++) {
                    Edge e = al.get(i);

                    if (color[e.dest] == 1) {
                        return false;
                    }

                    if (color[e.dest] == -1) {
                        color[e.dest] = 0;
                        queue.offer(e.dest);
                    }
                }
            } else {
                ArrayList<Edge> al = graph[k];

                for (int i = 0; i < al.size(); i++) {
                    Edge e = al.get(i);

                    if (color[e.dest] == 0) {
                        return false;
                    }

                    if (color[e.dest] == -1) {
                        color[e.dest] = 1;
                        queue.offer(e.dest);
                    }
                }
            }
        }
        return true;
    }

    static boolean cycle_directed(ArrayList<Edge> graph[]) {
        boolean visited[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (cycle_directed_util(graph, visited, stack, i)) {
                return true;
            }
        }
        return false;
    }

    static boolean cycle_directed_util(ArrayList<Edge> graph[], boolean visited[], boolean stack[], int start) {
        if (visited[start]) {
            return false;
        }
        visited[start] = true;
        stack[start] = true;
        ArrayList<Edge> al = graph[start];
        for (int i = 0; i < al.size(); i++) {
            Edge e = al.get(i);
            if (stack[e.dest]) {
                return true;
            }
            if (!visited[e.dest]) {
                if (cycle_directed_util(graph, visited, stack, e.dest)) {
                    return true;
                }
            }
        }
        stack[start] = false;
        return false;
    }

    static List<Integer> topological_sort(ArrayList<Edge> graph[]) {
        boolean visited[] = new boolean[graph.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < graph.length; i++) {
            topological_sort_util(graph, i, visited, stack);
        }
        List<Integer> list = new ArrayList<>();
        while (!stack.isEmpty()) {
            list.add(stack.pop());
        }
        return list;
    }

    static void topological_sort_util(ArrayList<Edge> graph[], int start, boolean visited[], Stack<Integer> stack) {
        if (visited[start]) {
            return;
        }
        visited[start] = true;
        ArrayList<Edge> al = graph[start];
        for (int i = 0; i < al.size(); i++) {
            Edge e = al.get(i);
            if (!visited[e.dest]) {
                topological_sort_util(graph, e.dest, visited, stack);
            }
        }
        stack.push(start);
    }

    static List<Integer> kahn_algo(ArrayList<Edge> graph[]) {
        int indegree[] = new int[graph.length];
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].size(); j++) {
                indegree[graph[i].get(j).dest]++;
            }
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int k = queue.poll();
            list.add(k);
            for (int j = 0; j < graph[k].size(); j++) {
                int p = graph[k].get(j).dest;
                indegree[p]--;
                if (indegree[p] == 0) {
                    queue.offer(p);
                }
            }
        }
        return list;
    }
    static void all_paths(ArrayList<Edge> graph[],int start,int end,List<List<Integer>>paths,List<Integer>path,boolean visited[]){
        if(visited[start])return;
        path.add(start);
		if(start==end){
			paths.add(new ArrayList<>(path));
			path.remove(path.size()-1);
			return;
		}
		visited[start]=true;
        ArrayList<Edge>al=graph[start];
        for(int i=0;i<al.size();i++){
            Edge e=al.get(i);
            if(!visited[e.dest]){
                all_paths(graph,e.dest,end,paths,path,visited);
            }
        }
        path.remove(path.size()-1);
		visited[start]=false;
    }
    
    static int[] dijkstra(ArrayList<Edge>graph[],int src){
        int cost[]=new int[graph.length];
        boolean visited[]=new boolean[graph.length];
        int minCost=0;
        int INF=Integer.MAX_VALUE;
        for(int i=0;i<cost.length;i++)cost[i]=INF;
        cost[src]=0;
        for(int i=0;i<graph.length;i++){
            ArrayList<Edge> list=graph[src];
            for(int j=0;j<list.size();j++){
                Edge e=list.get(j);
                if (!visited[e.dest])cost[e.dest] = Math.min(cost[e.dest], cost[src] + e.cost);
            }
            minCost=INF;
            for(int j=0;j<cost.length;j++){
                if(!visited[j]){
                    if(cost[j]<minCost){
                        minCost=cost[j];
                        src=j;
                    }
                }
            }
            visited[src]=true;
            if(minCost==INF)break;
        }
        return cost;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {0, 0, 0, 1, 0, 0},
            {0, 0, 0, 0, 0, 0},
            {0, 0, 0, 1, 0, 0},
            {0, 1, 0, 0, 0, 0},
            {1, 1, 0, 0, 0, 0},
            {1, 0, 1, 0, 0, 0}
        };

        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[matrix.length];

        create(matrix, graph);
        System.out.println("Graph representation:");
        print(graph);

        System.out.println("BFS traversal starting from vertex 0:");
        int visited_path[] = new int[graph.length];
        ArrayList<Integer> l = new ArrayList<>();
        BFS(graph, 0, l, visited_path);
        System.out.println(l);

        System.out.println("DFS traversal starting from vertex 3:");
        ArrayList<Integer> l1 = new ArrayList<>();
        boolean visited[] = new boolean[graph.length];
        DFS(graph, 3, visited, l1);
        System.out.println(l1);

        System.out.println("Checking if there is a path between vertex 0 and vertex 5:");
        boolean visitedPath[] = new boolean[graph.length];
        boolean pathExists = hasPath(graph, 0, 5, visitedPath);
        System.out.println("Path exists: " + pathExists);

        System.out.println("Checking for cycles in the graph:");
        boolean hasCycle = cycle_detection(graph);
        System.out.println("Cycle detected: " + hasCycle);

        System.out.println("Checking if the graph is bipartite:");
        int color[] = new int[graph.length];
        boolean isBipartite = bipartite(graph, color);
        System.out.println("Graph is bipartite: " + isBipartite);
        if (isBipartite) {
            for (int i = 0; i < color.length; i++) {
                System.out.print(color[i] + "\t");
            }
        }
        System.out.println("Checking for cycles in the directed graph:");
        boolean hasDirectedCycle = cycle_directed(graph);
        System.out.println("Cycle detected in directed graph: " + hasDirectedCycle);
        if (!hasDirectedCycle) {
            System.out.println("Topological sort of the directed graph:");
            List<Integer> topoSort = topological_sort(graph);
            System.out.println(topoSort);

            System.out.println("Topological sort using Kahn's algorithm:");
            List<Integer> kahnSort = kahn_algo(graph);
            System.out.println(kahnSort);
        }
		List<List<Integer>> paths = new ArrayList<>();
		List<Integer> path = new ArrayList<>();
		boolean visitedAllPaths[] = new boolean[graph.length];
		all_paths(graph, 5, 1, paths, path, visitedAllPaths);
		System.out.println("All paths from vertex 5 to vertex 1:");
		for (List<Integer> p : paths) {
			System.out.println(p);
		}
		System.out.println("Dijkstra's algorithm starting from vertex 5:");
		int[] shortestPaths = dijkstra(graph, 5);
		System.out.println("Shortest paths from vertex 5:");
		for (int i = 0; i < shortestPaths.length; i++) {
			System.out.println("Vertex " + i + ": " + (shortestPaths[i] == Integer.MAX_VALUE ? "INF" : shortestPaths[i]));
		}
    }
}
