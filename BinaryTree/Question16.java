public class Question16 {
    public static class Node {
        int val;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {
        int[] preorder = {8, 5, 1, 7, 10, 12};
        printPreorder(bstFromPreorder(preorder));
    }

    private static void printPreorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.val + " ");
        printPreorder(node.left);
        printPreorder(node.right);
    }

    private static int idx = 0;

    public static Node bstFromPreorder(int[] preorder) {
        return build(preorder, Integer.MAX_VALUE);
    }

    private static Node build(int[] preorder, int upperBound) {
        if (idx == preorder.length || preorder[idx] > upperBound) {
            return null;
        }

        Node root = new Node(preorder[idx++]);
        root.left = build(preorder, root.val);
        root.right = build(preorder, upperBound);
        return root;
    }
}
