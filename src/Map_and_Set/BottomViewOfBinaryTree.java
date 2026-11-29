package Map_and_Set;

import BinaryTrees.Revision.Node;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;

class pair1{
    Node node;
    int dist;

    public pair1(Node node, int dist) {
        this.node = node;
        this.dist = dist;
    }
}
public class BottomViewOfBinaryTree {
    public ArrayList<Integer> bottomView(Node root) {
        // code here
        ArrayList<Integer> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }
        TreeMap<Integer,Integer> map = new TreeMap<>();
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(root,0));
        while(!q.isEmpty()){
            pair front = q.remove();
            Node node = front.node;
            int dist = front.dist;
            map.put(dist,node.data);

            if(node.left != null){
                q.add(new pair(node.left,dist -1));
            }
            if(node.right != null){
                q.add(new pair(node.right,dist + 1));
            }
        }
        for(int ele : map.values()){
            ans.add(ele);
        }
        return ans;

    }
}
