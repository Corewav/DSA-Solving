// Last updated: 12/7/2026, 1:15:19 PM
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17
18    int currNum = 0;
19    int currFreq = 0;
20    int maxFreq = 0;
21    ArrayList<Integer> arr = new ArrayList<>();
22    public int[] findMode(TreeNode root) {
23        forRecursion(root);
24        return arr.stream().mapToInt(a->a).toArray();        
25    }
26    void forRecursion(TreeNode root){
27        if(root == null)
28        return;
29        forRecursion(root.left);
30        if(currNum == root.val)
31        currFreq++;
32        else{
33            currNum = root.val;
34            currFreq = 1;
35        }
36        if(currFreq == maxFreq)
37        arr.add(currNum);
38        else if(currFreq>maxFreq){
39            maxFreq = currFreq;
40            arr.clear();
41            arr.add(root.val);
42        }
43        forRecursion(root.right);
44    }
45}