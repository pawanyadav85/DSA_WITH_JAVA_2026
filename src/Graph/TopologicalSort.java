package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSort {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] indegree = new int[n];
        // Calculate indegree
        for (int i = 0; i < n; i++) {
            for (int ele : adj.get(i)) {
                indegree[ele]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        // Add vertices having indegree 0
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        while (!q.isEmpty()) {
            int vertex = q.remove();
            ans.add(vertex);
            for (int ele : adj.get(vertex)) {
                indegree[ele]--;
                if (indegree[ele] == 0) {
                    q.add(ele);
                }
            }
        }
        return ans;
    }
}

