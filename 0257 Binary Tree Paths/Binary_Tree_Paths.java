/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<String> list = new LinkedList<>();
    MyStack stack = new MyStack();
    public List<String> binaryTreePaths(TreeNode root) {
        // edge case if the tree is empty
        if(root == null){
            return list;
        }
        stack.push(root);
        helper(root);
        return list;
    }

    public void helper(TreeNode root){
        while(!stack.isEmpty()){
            TreeNode node = stack.peek();
            if (node.left == null && node.right == null){
                String str = stack.printStackWithArrows();
                list.add(str);
            }
            node = stack.pop();
            if(node.right != null){
                stack.push(node.right);
            }
            
            if(node.left != null){
                stack.push(node.left);
            }
        }
    }
}
class MyStack{
    private class Node {
        TreeNode val;
        Node next;

        // empty constructor
        Node() {  
        }

        Node(TreeNode val) { 
            this.val = val; 
            this.next = null;
        }

        Node(TreeNode val, Node nextNode) {
            this.val = val;
            this.next = nextNode;
        }
    }

    private Node head = null;
    private int size = 0;

    public void push(TreeNode term){
        if (head == null){
            head = new Node(term);
            size++;
            return;
        }

        Node node = new Node(term, head);
        head = node;
        size++;
    }

    public TreeNode pop(){
        if(size > 0){
            TreeNode nodeValue = head.val;
            head = head.next;
            size--;
            return nodeValue;
        }
        return null;
    }

    public TreeNode peek(){
        if (size > 0){
            return head.val;
        }
        return null;
    }

    public String printStackWithArrows(){
        // edge case for when the stack is empty
        if(size == 0){
            return "";
        }

        StringBuilder sb = new StringBuilder();
        Node curr = head;
        while (curr != null) {

            // we skip this on the first term
            if (sb.length() > 0) {
                sb.append("->");
            }
            sb.append(curr.val.val);
            curr = curr.next;
        }
        return sb.toString();
    }

    public boolean isEmpty(){
        return size == 0;
    }
}