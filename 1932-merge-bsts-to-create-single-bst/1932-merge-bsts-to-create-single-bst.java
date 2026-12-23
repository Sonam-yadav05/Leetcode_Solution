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
    public TreeNode canMerge(List<TreeNode> trees) {
        Map<Integer, TreeNode> map = new HashMap<>();
        Set<Integer> leaves = new HashSet<>();
        for(TreeNode root : trees) {
            map.put(root.val, root);
            if(root.left != null)
                leaves.add(root.left.val);
            if(root.right != null)
                leaves.add(root.right.val);
        }

        TreeNode root = null;

        for(TreeNode node : trees) {
            if(!leaves.contains(node.val)) {
                root = node;
                break;
            }
        }
        if(root == null)
            return null;

        map.remove(root.val);

        if(!dfs(root, Long.MIN_VALUE, Long.MAX_VALUE, map))
            return null;
        if(!map.isEmpty())
            return null;
        return root;
    }

    private boolean dfs(TreeNode node, long min, long max,
                        Map<Integer, TreeNode> map) {

        if(node == null)
            return true;

        if(node.val <= min || node.val >= max)
            return false;

        if(node.left == null && node.right == null) {
            TreeNode merge = map.remove(node.val);

            if(merge != null) {
                node.left = merge.left;
                node.right = merge.right;
            }
        }

        return dfs(node.left, min, node.val, map) &&
               dfs(node.right, node.val, max, map);
    }
}
