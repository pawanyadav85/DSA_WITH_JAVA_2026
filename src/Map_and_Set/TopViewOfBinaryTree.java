package Map_and_Set;

import BinaryTrees.Revision.Node;

import java.util.*;
class pair{
   Node node;
   int dist;

    public pair(Node node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}

public class TopViewOfBinaryTree {
    public ArrayList<Integer> topView(Node root) {

        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }
        Queue<pair> q = new LinkedList<>();
        TreeMap<Integer,Integer> map = new TreeMap<>();
        q.add(new pair(root,0));
        while(!q.isEmpty()){
            pair front = q.remove();
            Node node = front.node;
            int dist = front.dist;
            if(map.containsKey(dist)){
                map.put(dist,root.data);
            }
            if(root.left != null){
                q.add(new pair(node.left,dist - 1));
            }
            if(root.right != null){
                q.add(new pair(node.right,dist + 1));
            }
        }
        for (int val : map.values()){
            ans.add(val);
        }
        return ans;
    }
}
