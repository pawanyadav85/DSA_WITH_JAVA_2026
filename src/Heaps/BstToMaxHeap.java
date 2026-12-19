package Heaps;

import BinaryTrees.Revision.Node;
import java.util.ArrayList;



public class BstToMaxHeap {
    static int idx;
    public static void convertToMaxHeap(Node root) {
        // code here
        idx = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        inorder(root,ans);
        postOrder(root,ans);

    }

    private static void postOrder(Node root, ArrayList<Integer> ans) {
        if(root == null){
            return;
        }
        postOrder(root.left,ans);
        postOrder(root.right,ans);
        root.data = ans.get(idx++);
    }

    public static void inorder(Node root,  ArrayList<Integer> ans){
        if(root == null){
            return;
        }
        inorder(root.left , ans);
        ans.add(root.data);
        inorder(root.right , ans);
    }
}
