import java.util.LinkedList;
import java.util.Queue;

public class Question12 {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static class Pair {
        TreeNode node;
        long idx;

        Pair(TreeNode node, long idx) {
            this.node = node;
            this.idx = idx;
        }
    }

    public static void main(String[] args) {
        Integer[] values = {1, 3, 2, 5, 3, null, 9};
        TreeNode root = buildTree(values);
        System.out.println(new Question12().widthOfBinaryTree(root));
    }

    private static TreeNode buildTree(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null) {
            return null;
        }

        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode parent = queue.poll();

            if (i < values.length && values[i] != null) {
                parent.left = new TreeNode(values[i]);
                queue.offer(parent.left);
            }
            i++;

            if (i < values.length && values[i] != null) {
                parent.right = new TreeNode(values[i]);
                queue.offer(parent.right);
            }
            i++;
        }

        return root;
    }

    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Queue<Pair> queue = new LinkedList<>();
        queue.offer(new Pair(root, 0));
        long maxWidth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            long minIdx = queue.peek().idx;
            long first = 0;
            long last = 0;

            for (int i = 0; i < size; i++) {
                Pair curr = queue.poll();
                long curIdx = curr.idx - minIdx;
                if (i == 0) first = curIdx;
                if (i == size - 1) last = curIdx;

                if (curr.node.left != null) {
                    queue.offer(new Pair(curr.node.left, 2 * curIdx));
                }
                if (curr.node.right != null) {
                    queue.offer(new Pair(curr.node.right, 2 * curIdx + 1));
                }
            }

            maxWidth = Math.max(maxWidth, last - first + 1);
        }

        return (int) maxWidth;
    }
}
