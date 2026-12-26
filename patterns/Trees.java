import static java.lang.IO.println;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

void main() {
  //       1
  //      / \
  //     2   3
  //    / \   \
  //   4   5   6
  TreeNode root =
      new TreeNode(
          1,
          new TreeNode(2, new TreeNode(4, null, null), new TreeNode(5, null, null)),
          new TreeNode(3, null, new TreeNode(6, null, null)));
  println("maxDepth=" + maxDepth(root));
  println("diameter=" + diameter(root));
  println("levelOrder=" + levelOrder(root));
  println("inorder=" + inorder(root));
  println("lca(4,6)=" + lca(root, 4, 6).val);
  println("emptyDepth=" + maxDepth(null));
  println("emptyDiameter=" + diameter(null));
}

/* Binary tree node. */
class TreeNode {
  int val;
  TreeNode left;
  TreeNode right;

  TreeNode(int val, TreeNode left, TreeNode right) {
    this.val = val;
    this.left = left;
    this.right = right;
  }
}

/* Returns tree height in nodes; O(n) time, O(h) recursion space. */
int maxDepth(TreeNode root) {
  if (root == null) {
    return 0;
  }
  return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
}

/* Returns the longest path length in edges between any two nodes; O(n) time. */
int diameter(TreeNode root) {
  int[] best = {0};
  height(root, best);
  return best[0];
}

/* DFS helper returning height in nodes and updating the best edge-count diameter; O(n) time. */
int height(TreeNode node, int[] best) {
  if (node == null) {
    return 0;
  }
  int left = height(node.left, best);
  int right = height(node.right, best);
  best[0] = Math.max(best[0], left + right);
  return 1 + Math.max(left, right);
}

/* Level-order (BFS) traversal; O(n) time and space. */
List<Integer> levelOrder(TreeNode root) {
  List<Integer> res = new ArrayList<>();
  if (root == null) {
    return res;
  }
  Queue<TreeNode> q = new ArrayDeque<>();
  q.offer(root);
  while (!q.isEmpty()) {
    TreeNode cur = q.poll();
    res.add(cur.val);
    if (cur.left != null) {
      q.offer(cur.left);
    }
    if (cur.right != null) {
      q.offer(cur.right);
    }
  }
  return res;
}

/* Recursive in-order traversal; O(n) time, O(h) recursion space. */
List<Integer> inorder(TreeNode root) {
  List<Integer> res = new ArrayList<>();
  inorder(root, res);
  return res;
}

/* DFS helper appending in-order values; O(n) time. */
void inorder(TreeNode node, List<Integer> res) {
  if (node == null) {
    return;
  }
  inorder(node.left, res);
  res.add(node.val);
  inorder(node.right, res);
}

/* Lowest common ancestor of distinct values p and q; O(n) time, O(h) space. */
TreeNode lca(TreeNode node, int p, int q) {
  if (node == null || node.val == p || node.val == q) {
    return node;
  }
  TreeNode left = lca(node.left, p, q);
  TreeNode right = lca(node.right, p, q);
  if (left != null && right != null) {
    return node;
  }
  return left != null ? left : right;
}
