package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CycleUndirectedGraph {
    public class Pair {
        int vertex;
        int parent;
        public Pair(int vertex, int parent) {
            this.vertex = vertex;
            this.parent = parent;
        }
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                if (bfs(i, vis, adj)) {
                    return true;
                }
            }
        }
        return false;
    }
    private boolean bfs(int src, boolean[] vis,
                        ArrayList<ArrayList<Integer>> adj) {

        vis[src] = true;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(src, -1));
        while (!q.isEmpty()) {
            Pair front = q.remove();
            int vertex = front.vertex;
            int parent = front.parent;
            for (int ele : adj.get(vertex)) {
                if (!vis[ele]) {
                    vis[ele] = true;
                    q.add(new Pair(ele, vertex));
                } else if (ele != parent) {
                    return true;
                }
            }
        }
        return false;
    }
}
