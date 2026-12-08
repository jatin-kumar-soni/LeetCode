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
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
         List<List<Integer>>ans=new ArrayList<>();
 if(root == null)
 {
    return ans;
 }
        
   
           Queue<TreeNode>q=new LinkedList<>();
        q.add(root);
    while(!q.isEmpty())
    {
        int size=q.size();
        ArrayList<Integer>result=new ArrayList<>();
        while(size -- > 0)
        {
            TreeNode temp = q.peek();
            q.remove();
            result.add(temp.val);
            if(temp.left!=null)
            {
                q.add(temp.left);
            }
            if(temp.right!=null)
            {
                q.add(temp.right);
            }
            
            
        }
        ans.add(result);
    }
    Collections.reverse(ans);
    return ans;
    }
}